package Level;

import Builders.FrameBuilder;
import Enemies.WaveAttack;
import 
Engine.ImageLoader;
import Engine.Key;
import Engine.KeyLocker;
import Engine.Keyboard;
import Engine.SoundEffect;
import GameObject.GameObject;
import GameObject.SpriteSheet;
import Players.Cat;
import Utils.AirGroundState;
import Utils.Direction;
import Utils.Point;
import EnhancedMapTiles.*;

import java.util.ArrayList;

import Enemies.Fireball;
import Enemies.Lightning;

import static javax.swing.UIManager.put;
import Engine.GraphicsHandler;
import java.awt.Color;

public abstract class Player extends GameObject {
    // values that affect player movement
    protected float walkSpeed = 0;
    protected float gravity = 0;
    protected float preFreezeGravity = 0;
    protected float jumpHeight = 0;
    protected float jumpDegrade = 0;
    protected float terminalVelocityY = 0;
    protected float momentumYIncrease = 0;
    protected int fireAnimationTimer = 0;
    protected int waveAnimationTimer = 0;
    protected int lightningAnimationTimer = 0;
    protected int earthAnimationTimer = 0;

    // values used to handle player movement
    protected float jumpForce = 0;
    protected float momentumY = 0;
    protected float moveAmountX, moveAmountY;
    protected float lastAmountMovedX, lastAmountMovedY;

    // Element Powers
    protected float coolDown = 0;
    protected float earthCoolDown = 0;
    private int currentLevel = 1;

    // values used to keep track of player's current state
    protected PlayerState playerState;
    protected PlayerState previousPlayerState;
    protected Direction facingDirection;
    protected AirGroundState airGroundState;
    protected AirGroundState previousAirGroundState;
    protected LevelState levelState;

    protected SoundEffect jumpSound;
    protected SoundEffect hurtSound;
    protected SoundEffect earthSound;

    protected ArrayList<PlayerListener> listeners = new ArrayList<>();

    // define keys
    protected KeyLocker keyLocker = new KeyLocker();
    protected Key JUMP_KEY = Key.UP;
    protected Key MOVE_LEFT_KEY = Key.LEFT;
    protected Key MOVE_RIGHT_KEY = Key.RIGHT;
    protected Key CROUCH_KEY = Key.DOWN;
    protected Key FIRE_KEY = Key.Z;
    protected Key WAVE_KEY = Key.X;
    protected Key LIGHTNING_KEY = Key.C;
    protected Key EARTH_KEY = Key.V;

    private boolean frozen = false;
    private boolean airAfterLightning = false;

    private float speedMultiplier = 1f;

    protected boolean isInvincible = false;

    // PLAYER HEALTH SYSTEM
    protected int health = 100;
    protected final int maxHealth = 100;
    protected int damageCooldown = 0;

    public Player(SpriteSheet spriteSheet, float x, float y, String startingAnimationName) {
        super(spriteSheet, x, y, startingAnimationName);
        facingDirection = Direction.RIGHT;
        airGroundState = AirGroundState.AIR;
        previousAirGroundState = airGroundState;
        playerState = PlayerState.STANDING;
        previousPlayerState = playerState;
        levelState = LevelState.RUNNING;

        jumpSound = new SoundEffect();
        jumpSound.load("/Audio/JUMPAGE_TWO.wav");

        hurtSound = new SoundEffect();
        hurtSound.load("/Audio/DAMAGE_OW.wav");

        earthSound = new SoundEffect();
        earthSound.load("/Audio/Earf.wav");
    }

    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
        if (frozen) {
            playerState = PlayerState.STANDING;
            currentAnimationName = "STANDING_RIGHT";
            currentFrameIndex = 0;
        } else if (airGroundState == AirGroundState.GROUND) {
            playerState = PlayerState.STANDING;
        }
    }

    public void setCurrentLevel(int level) {
        currentLevel = level;
    }

    public void setAirGroundState(AirGroundState airGroundState) {
        this.airGroundState = airGroundState;
    }

    public void update() {
        moveAmountX = 0;
        moveAmountY = 0;
        

        if (damageCooldown > 0) {
            damageCooldown--;
        }

        if (coolDown != 0) {
            coolDown--;
        }

        if (earthCoolDown != 0) {
            earthCoolDown--;
        }

        if (airGroundState == AirGroundState.GROUND) {
            airAfterLightning = false;
        }

        if (levelState == LevelState.RUNNING) {
            applyGravity();

            do {
                previousPlayerState = playerState;
                handlePlayerState();
            } while (previousPlayerState != playerState);

            previousAirGroundState = airGroundState;

            lastAmountMovedX = super.moveXHandleCollision(moveAmountX);
            lastAmountMovedY = super.moveYHandleCollision(moveAmountY);

            if (levelState == LevelState.RUNNING &&
                map.getHeightPixels() > 0 &&
                getY() > map.getHeightPixels()) {
                health = 0;
                levelState = LevelState.PLAYER_DEAD;
            }

            handlePlayerAnimation();
            updateLockedKeys();
            super.update();
        }

        else if (levelState == LevelState.LEVEL_COMPLETED) {
            updateLevelCompleted();
        }

        else if (levelState == LevelState.PLAYER_DEAD) {
            updatePlayerDead();
        }
    }

    protected void applyGravity() {
        if (frozen && airGroundState == AirGroundState.AIR) {
            return;
        }

        moveAmountY += gravity + momentumY;
    }

    protected void handlePlayerState() {
        switch (playerState) {
            case STANDING:
                playerShootLightning();
                playerStanding();
                playerShootFire();
                playerShootWave();
                break;

            case WALKING:
                playerShootLightning();
                playerWalking();
                playerShootFire();
                playerShootWave();
                break;

            case CROUCHING:
                playerShootLightning();
                playerCrouching();
                playerShootFire();
                playerShootWave();
                break;

            case JUMPING:
                playerShootLightning();
                playerJumping(1.0f);
                playerShootFire();
                playerShootWave();
                playerEarthHand();
                break;
        }
    }

    protected void playerStanding() {
        if (frozen) {
            return;
        }

        if (Keyboard.isKeyDown(MOVE_LEFT_KEY) ||
            Keyboard.isKeyDown(MOVE_RIGHT_KEY)) {
            playerState = PlayerState.WALKING;
        } else if (Keyboard.isKeyDown(JUMP_KEY) &&
                   !keyLocker.isKeyLocked(JUMP_KEY)) {
            keyLocker.lockKey(JUMP_KEY);
            playerState = PlayerState.JUMPING;
        } else if (Keyboard.isKeyDown(CROUCH_KEY)) {
            playerState = PlayerState.CROUCHING;
        }
    }

    // player WALKING state logic
    protected void playerWalking() {


        if (frozen) {
            return;
        }


        if (Keyboard.isKeyDown(MOVE_LEFT_KEY)) {
            moveAmountX -= walkSpeed * speedMultiplier;
            facingDirection = Direction.LEFT;
        }


        else if (Keyboard.isKeyDown(MOVE_RIGHT_KEY)) {
            moveAmountX += walkSpeed * speedMultiplier;
            facingDirection = Direction.RIGHT;
        }


        else if (Keyboard.isKeyUp(MOVE_LEFT_KEY) && Keyboard.isKeyUp(MOVE_RIGHT_KEY)) {
            playerState = PlayerState.STANDING;
        }


        if (Keyboard.isKeyDown(JUMP_KEY) && !keyLocker.isKeyLocked(JUMP_KEY)) {
            keyLocker.lockKey(JUMP_KEY);
            playerState = PlayerState.JUMPING;
        }


        else if (Keyboard.isKeyDown(CROUCH_KEY)) {
            playerState = PlayerState.CROUCHING;
        }
    }


    protected void playerCrouching() {
        if (frozen) {
            return;
        }

        if (Keyboard.isKeyUp(CROUCH_KEY)) {
            playerState = PlayerState.STANDING;
        }

        if (Keyboard.isKeyDown(JUMP_KEY) &&
            !keyLocker.isKeyLocked(JUMP_KEY)) {
            keyLocker.lockKey(JUMP_KEY);
            playerState = PlayerState.JUMPING;
        }
    }

    // player JUMPING state logic

    public void playerJumping(float multiplier) {
        playerJumping(multiplier, true);
    }
    public void playerJumping(float multiplier, boolean playJumpSound) {


        if (frozen) {
            return;
        }


        if (previousAirGroundState == AirGroundState.GROUND && airGroundState == AirGroundState.GROUND) {


            currentAnimationName = facingDirection == Direction.RIGHT ? "JUMP_RIGHT" : "JUMP_LEFT";


            airGroundState = AirGroundState.AIR;
            jumpForce = jumpHeight * multiplier;

            if (playJumpSound && jumpSound != null) {
                jumpSound.play();
            }


            if (jumpForce > 0) {
                moveAmountY -= jumpForce;
                jumpForce -= jumpDegrade;


                if (jumpForce < 0) {
                    jumpForce = 0;
                }
            }
        }


        else if (airGroundState == AirGroundState.AIR) {
            if (jumpForce > 0) {
                moveAmountY -= jumpForce;
                jumpForce -= jumpDegrade;


                if (jumpForce < 0) {
                    jumpForce = 0;
                }
            }


            // allows movement while in the air
            if (Keyboard.isKeyDown(MOVE_LEFT_KEY)) {
                moveAmountX -= walkSpeed * speedMultiplier;
                facingDirection = Direction.LEFT;
            }


            else if (Keyboard.isKeyDown(MOVE_RIGHT_KEY)) {
                moveAmountX += walkSpeed * speedMultiplier;
                facingDirection = Direction.RIGHT;
            }


            if (moveAmountY > 0) {
                increaseMomentum();
            }
        }


        else if (previousAirGroundState == AirGroundState.AIR && airGroundState == AirGroundState.GROUND) {
            playerState = PlayerState.STANDING;
        }
    }


    protected void playerShootFire() {
        if (frozen) {
            return;
        }

        if (Keyboard.isKeyDown(FIRE_KEY) &&
            !keyLocker.isKeyLocked(FIRE_KEY) &&
            coolDown == 0 && currentLevel >= 1) {

            keyLocker.lockKey(FIRE_KEY);
            shootFire();
            fireAnimationTimer = 15;
        }
    }

    protected void increaseMomentum() {
        momentumY += momentumYIncrease;

        if (momentumY > terminalVelocityY) {
            momentumY = terminalVelocityY;
        }
    }

    protected void updateLockedKeys() {
        if (Keyboard.isKeyUp(JUMP_KEY)) {
            keyLocker.unlockKey(JUMP_KEY);
        }

        if (Keyboard.isKeyUp(FIRE_KEY)) {
            keyLocker.unlockKey(FIRE_KEY);
        }

        if (Keyboard.isKeyUp(WAVE_KEY)) {
            keyLocker.unlockKey(WAVE_KEY);
        }

        if (Keyboard.isKeyUp(LIGHTNING_KEY)) {
            keyLocker.unlockKey(LIGHTNING_KEY);
        }

        if (Keyboard.isKeyUp(EARTH_KEY)) {
            keyLocker.unlockKey(EARTH_KEY);
        }
    }

    protected void handlePlayerAnimation() {
        if (fireAnimationTimer > 0) {
            fireAnimationTimer--;
            this.currentAnimationName =
                facingDirection == Direction.RIGHT ? "SWIM_STAND_RIGHT" : "SWIM_STAND_LEFT";
            return;
        }

        if (waveAnimationTimer > 0) {
            waveAnimationTimer--;
            this.currentAnimationName =
                facingDirection == Direction.RIGHT ? "WAVE_RIGHT" : "WAVE_LEFT";
            return;
        }

        if (lightningAnimationTimer > 0) {
            lightningAnimationTimer--;
            this.currentAnimationName =
                facingDirection == Direction.RIGHT ? "BOLT_RIGHT" : "BOLT_LEFT";
            return;
        }

        if (earthAnimationTimer > 0) {
            earthAnimationTimer--;
            this.currentAnimationName =
                    facingDirection == Direction.RIGHT ? "EARTH_RIGHT" : "EARTH_LEFT";
            return;
        }

        if (playerState == PlayerState.STANDING) {
            this.currentAnimationName =
                facingDirection == Direction.RIGHT ? "STAND_RIGHT" : "STAND_LEFT";

            int centerX = Math.round(getBounds().getX1()) +
                Math.round(getBounds().getWidth() / 2f);
            int centerY = Math.round(getBounds().getY1()) +
                Math.round(getBounds().getHeight() / 2f);

            MapTile currentMapTile = map.getTileByPosition(centerX, centerY);

            if (currentMapTile != null &&
                currentMapTile.getTileType() == TileType.WATER) {
                this.currentAnimationName =
                    facingDirection == Direction.RIGHT ? "SWIM_STAND_RIGHT" : "SWIM_STAND_LEFT";
            }

        } else if (playerState == PlayerState.WALKING) {
            this.currentAnimationName =
                facingDirection == Direction.RIGHT ? "WALK_RIGHT" : "WALK_LEFT";

        } else if (playerState == PlayerState.CROUCHING) {
            this.currentAnimationName =
                facingDirection == Direction.RIGHT ? "CROUCH_RIGHT" : "CROUCH_LEFT";

        } else if (playerState == PlayerState.JUMPING) {
            if (lastAmountMovedY <= 0) {
                this.currentAnimationName =
                    facingDirection == Direction.RIGHT ? "JUMP_RIGHT" : "JUMP_LEFT";
            } else {
                this.currentAnimationName =
                    facingDirection == Direction.RIGHT ? "FALL_RIGHT" : "FALL_LEFT";
            }
        }
    }

    @Override
    public void onEndCollisionCheckX(boolean hasCollided,
                                     Direction direction,
                                     MapEntity entityCollidedWith) {
    }

    @Override
    public void onEndCollisionCheckY(boolean hasCollided,
                                     Direction direction,
                                     MapEntity entityCollidedWith) {
        if (direction == Direction.DOWN) {
            if (hasCollided) {
                momentumY = 0;
                airGroundState = AirGroundState.GROUND;
            } else {
                playerState = PlayerState.JUMPING;
                airGroundState = AirGroundState.AIR;
            }

        } else if (direction == Direction.UP) {
            if (hasCollided) {
                jumpForce = 0;
            }
        }
    }

    // PLAYER DAMAGE / HEALTH

    public void hurtPlayer(MapEntity mapEntity) {
        if (isInvincible) {
            return;
        }

        if (levelState != LevelState.RUNNING) {
            return;
        }

        if (damageCooldown > 0) {
            return;
        }

        if (mapEntity instanceof Enemy) {
            Enemy enemy = (Enemy) mapEntity;

            health -= enemy.getDamage();

            if (health < 0) {
                health = 0;
            }

            damageCooldown = 60;

            if (hurtSound != null) {
                hurtSound.play();
            }

            if (health == 0) {
                levelState = LevelState.PLAYER_DEAD;
            }
        }
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void completeLevel() {
        levelState = LevelState.LEVEL_COMPLETED;
    }

    public void completeLevelInstantly() {
    levelState = LevelState.LEVEL_COMPLETED;
    for (PlayerListener listener : listeners) {
        listener.onLevelCompleted();
    }
}

    public void updateLevelCompleted() {
        if (airGroundState != AirGroundState.GROUND &&
            map.getCamera().containsDraw(this)) {

            currentAnimationName = "FALL_RIGHT";
            applyGravity();
            increaseMomentum();
            super.update();
            moveYHandleCollision(moveAmountY);

        } else if (map.getCamera().containsDraw(this)) {

            currentAnimationName = "WALK_RIGHT";
            super.update();
            moveXHandleCollision(walkSpeed);

        } else {
            for (PlayerListener listener : listeners) {
                listener.onLevelCompleted();
            }
        }
    }

    public void updatePlayerDead() {
        if (!currentAnimationName.startsWith("DEATH")) {

            if (facingDirection == Direction.RIGHT) {
                currentAnimationName = "DEATH_RIGHT";
            } else {
                currentAnimationName = "DEATH_LEFT";
            }

            super.update();

        } else if (currentFrameIndex != getCurrentAnimation().length - 1) {
            super.update();

        } else if (currentFrameIndex == getCurrentAnimation().length - 1) {

            if (map.getCamera().containsDraw(this)) {
                moveY(3);
            } else {
                for (PlayerListener listener : listeners) {
                    listener.onDeath();
                }
            }
        }
    }

    public PlayerState getPlayerState() {
        return playerState;
    }

    public void setPlayerState(PlayerState playerState) {
        this.playerState = playerState;
    }

    public AirGroundState getAirGroundState() {
        return airGroundState;
    }

    public Direction getFacingDirection() {
        return facingDirection;
    }

    public void setFacingDirection(Direction facingDirection) {
        this.facingDirection = facingDirection;
    }

    public void setLevelState(LevelState levelState) {
        this.levelState = levelState;
    }

    public void addListener(PlayerListener listener) {
        listeners.add(listener);
    }

    // Uncomment this to have game draw player's bounds

    // public void draw(GraphicsHandler graphicsHandler) {
    //     super.draw(graphicsHandler);
    //     drawBounds(graphicsHandler, new Color(255, 0, 0, 100));
    // }

    // Shoots a fireball from the player
    public void shootFire() {
        int fireballX;
        float movementSpeed;

        if (facingDirection == Direction.RIGHT) {
            fireballX = Math.round(getX()) + getWidth();
            movementSpeed = 5.0f;
        } else {
            fireballX = Math.round(getX() - 21);
            movementSpeed = -5.0f;
        }

        int fireballY = Math.round(getY()) + 15;

        Fireball fireball = new Fireball(
            new Point(fireballX, fireballY),
            movementSpeed,
            60,
            true,
            this.facingDirection
        );

        map.addEnemy(fireball);
        coolDown = 30;
    }

    protected void playerShootWave() {
        if (frozen) {
            return;
        }

        if (Keyboard.isKeyDown(WAVE_KEY) &&
            !keyLocker.isKeyLocked(WAVE_KEY) &&
            coolDown == 0 && currentLevel >= 2) {

            keyLocker.lockKey(WAVE_KEY);
            shootWave();
            waveAnimationTimer = 15;
        }
    }

    public void shootWave() {
        int waveX;
        float movementSpeed;

        if (facingDirection == Direction.RIGHT) {
            waveX = Math.round(getX()) + getWidth();
            movementSpeed = 5.0f;
        } else {
            waveX = Math.round(getX() - 21);
            movementSpeed = -5.0f;
        }

        int waveY = Math.round(getY()) + 15;

        WaveAttack wave = new WaveAttack(
            new Point(waveX, waveY),
            movementSpeed,
            60,
            true,
            this
        );

        map.addEnemy(wave);
        coolDown = 30;
    }

    public void shootLightning() {
        setFrozen(true);

        float lightningX = this.getLocation().x;
        float lightningY = this.getLocation().y - 144;

        Point lightningLocation = new Point(lightningX, lightningY);

        Lightning lightning = new Lightning(lightningLocation, map, this);

        map.addEnemy(lightning);
        coolDown = 30;
    }

    public void playerShootLightning() {
        if (frozen) {
            return;
        }

        if (Keyboard.isKeyDown(LIGHTNING_KEY) &&
            !keyLocker.isKeyLocked(LIGHTNING_KEY) &&
            coolDown == 0 && currentLevel >= 3 &&
            airAfterLightning == false) {

            keyLocker.lockKey(LIGHTNING_KEY);
            shootLightning();

            if (airGroundState == AirGroundState.AIR) {
                airAfterLightning = true;
            }

            lightningAnimationTimer = 15;
        }
    }

    public void playerBuildPlatform() {
        Point spawnPoint = new Point(getX(), getBounds().getY2() + 8);
        map.addEnhancedMapTile(
            new EarthPlatform(spawnPoint, "EarthHandPlatform.png")
        );
    }

    protected void playerEarthHand() {
        if (frozen) {
            return;
        }

        if (Keyboard.isKeyDown(EARTH_KEY) &&
            !keyLocker.isKeyLocked(EARTH_KEY) &&
            earthCoolDown == 0 && currentLevel >= 4) {

            keyLocker.lockKey(EARTH_KEY);
            playerBuildPlatform();
            earthCoolDown = 150;
            earthAnimationTimer = 15;

            ((Cat) this).playEarthAnimation();
            earthSound.play();
        }
    }

    // speed Multiplier for speed ring
    public float setSpeedMultiplier(float multiplier) {
        speedMultiplier = multiplier;
        return speedMultiplier;
    }
}