package Enemies;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

import Builders.FrameBuilder;
import Engine.ImageLoader;
import EnhancedMapTiles.EarthPlatform;
import GameObject.Frame;
import GameObject.ImageEffect;
import GameObject.SpriteSheet;
import Level.Enemy;
import Level.EnhancedMapTile;
import Level.MapEntityStatus;
import Level.NPC;
import Level.Player;
import NPCs.Torch;
import Utils.*;

public class purpleFireball extends Fireball {
    private final float scale;
    private final Maldor maldor;
    private float moveYOnReflect = 0;
    private float moveXOnReflect = 0;
    private ArrayList<EnhancedMapTile> mapTiles;
    private boolean reflected = false;

    public purpleFireball(Point point, Direction direction, Maldor maldor) {
        super(point, 2.5f, 300, false, direction, "purpleFireball.png", 16, 16);
        this.scale = 7.0f;
        canBePushed = false;
        this.maldor = maldor;
        setIsUpdateOffScreen(true);
        try {
            hitSound = new Engine.SoundEffect();
            hitSound.load("/Audio/FIREBALL_HIT_THING.wav");
        } catch (Exception e) {
            hitSound = null;
        }

        // loadAnimations() already ran inside super() while scale was still 0,
        // so rebuild the frames now that the real scale is known
        this.animations = loadAnimations(new SpriteSheet(ImageLoader.load("purpleFireball.png"), 16, 16));
        
        switch (direction) {
            case DOWN:
                switch (maldor.facingDirection) {
                    case UP:
                        currentAnimationName = "PURPLE_BOULDER";
                        break;
                    case DOWN:
                        currentAnimationName = "ORB";
                        break;
                    case RIGHT:
                        currentAnimationName = "PURPLE_WAVE_DOWN";
                        break;
                    case LEFT:
                        currentAnimationName = "PURPLE_FIRE_DOWN";
                        break;
                    default:
                        currentAnimationName = "ORB";
                        break;
                }
                break;
            case UP:
                switch (maldor.facingDirection) {
                    case UP:
                        currentAnimationName = "BOULDER";
                        break;
                    case DOWN:
                        currentAnimationName = "PURPLE_ORB";
                        break;
                    case RIGHT:
                        currentAnimationName = "PURPLE_WAVE_UP";
                        break;
                    case LEFT:
                        currentAnimationName = "PURPLE_FIRE_UP";
                        break;
                    default:
                        currentAnimationName = "ORB";
                        break;
                }
                movementSpeed = movementSpeed * -1;
                break;
            case LEFT:
                switch (maldor.facingDirection) {
                    case UP:
                        currentAnimationName = "PURPLE_BOULDER";
                        break;
                    case DOWN:
                        currentAnimationName = "PURPLE_ORB";
                        break;
                    case RIGHT:
                        currentAnimationName = "PURPLE_WAVE_LEFT";
                        break;
                    case LEFT:
                        currentAnimationName = "LEFT_FIRE";
                        break;
                    default:
                        currentAnimationName = "ORB";
                        break;
                }
                movementSpeed = movementSpeed * -1;
                break;
            case RIGHT:
                switch (maldor.facingDirection) {
                    case UP:
                        currentAnimationName = "PURPLE_BOULDER";
                        break;
                    case DOWN:
                        currentAnimationName = "PURPLE_ORB";
                        break;
                    case RIGHT:
                        currentAnimationName = "RIGHT_WAVE";
                        break;
                    case LEFT:
                        currentAnimationName = "PURPLE_FIRE_RIGHT";
                        break;
                    default:
                        currentAnimationName = "ORB";
                        break;
                }
                break;
            default:
                currentAnimationName = "ORB";
                break;
        }
        updateCurrentFrame();
    }

    @Override
    public void update(Player player) {
        super.update();

        if (existenceFrames == 0) {
            this.mapEntityStatus = MapEntityStatus.REMOVED;
        } else {
            if (direction == Direction.LEFT || direction == Direction.RIGHT) {
                moveX(movementSpeed);
                moveY(moveYOnReflect);
            } else if (direction == Direction.UP || direction == Direction.DOWN)  {
                moveY(movementSpeed);
                moveX(moveXOnReflect);
            }
            enemies = map.getEnemies();
            for (Enemy enemy : enemies) {
                if (enemy instanceof Maldor) {
                    if (fromPlayer && this.intersects(enemy)) {
                        maldor.takeDamage(5.0f, true);
                        if (hitSound != null) {
                            hitSound.play();
                        }
                        this.setMapEntityStatus(MapEntityStatus.REMOVED);
                        break;
                    }
                    
                }
            }
            checkIfDeflect();
            if (this.intersects(player)) {
                touchedPlayer(player);
            }
            existenceFrames--;
        }
    }

    public void checkIfDeflect() {
        if (reflected) {
            return;
        }
        float myX = getBounds().getX1() + getBounds().getWidth() / 2f;
        float myY = getBounds().getY1() + getBounds().getHeight() / 2f;
        float targetX = maldor.getBounds().getX1() + maldor.getBounds().getWidth() / 2f;
        float targetY = maldor.getBounds().getY1() + maldor.getBounds().getHeight() / 2f;

        for (Enemy enemy : map.getEnemies()) {
            if (enemy == this || !this.intersects(enemy)) {
                continue;
            }
            if (enemy instanceof Fireball && !(enemy instanceof purpleFireball)
                    && currentAnimationName.equals("LEFT_FIRE")) {
                currentAnimationName = "RIGHT_FIRE";
                movementSpeed = (targetX - myX) / 60;
                moveYOnReflect = (targetY - myY) / 60;
                enemy.setMapEntityStatus(MapEntityStatus.REMOVED);
            } else if (enemy instanceof WaveAttack && currentAnimationName.equals("RIGHT_WAVE")) {
                currentAnimationName = "LEFT_WAVE";
                movementSpeed = (targetX - myX) / 60;
                moveYOnReflect = (targetY - myY) / 60;
                enemy.setMapEntityStatus(MapEntityStatus.REMOVED);
            } else if (enemy instanceof Lightning && currentAnimationName.equals("ORB")) {
                movementSpeed = (targetY - myY) / 60;
                moveXOnReflect = (targetX - myX) / 60;
            } else {
                continue;
            }
            fromPlayer = true;
            reflected = true;
            return;
        }

        mapTiles = map.getEnhancedMapTiles();
        for (EnhancedMapTile tile : mapTiles) {
            if (this.intersects(tile) && tile instanceof EarthPlatform
                    && currentAnimationName.equals("BOULDER")) {
                movementSpeed = (targetY - myY) / 60;
                moveXOnReflect = (targetX - myX) / 60;
                fromPlayer = true;
                reflected = true;
                return;
            }
        }
    }

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
            put("LEFT_LAVA", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 0))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("RIGHT_LAVA", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 0))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("UP_LAVA", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 1))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_VERTICAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("DOWN_LAVA", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 1))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_FIRE_LEFT", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 0))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_FIRE_RIGHT", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 0))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_FIRE_UP", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 1))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_VERTICAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_FIRE_DOWN", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(0, 1))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("LEFT_FIRE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(1, 0))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("RIGHT_FIRE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(1, 0))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("UP_FIRE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(1, 1))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_VERTICAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("DOWN_FIRE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(1, 1))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("LEFT_WAVE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(2, 0))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("RIGHT_WAVE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(2, 0))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("UP_WAVE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(2, 1))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_VERTICAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("DOWN_WAVE", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(2, 1))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_WAVE_LEFT", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(5, 0))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_WAVE_RIGHT", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(5, 0))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_WAVE_UP", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(5, 1))
                            .withScale(purpleFireball.this.scale)
                            .withImageEffect(ImageEffect.FLIP_VERTICAL)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_WAVE_DOWN", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(5, 1))
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("ORB", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(3, 0), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(3, 1), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(3, 2), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(3, 3), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_ORB", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(6, 0), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(6, 1), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(6, 2), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(6, 3), 10)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("BOULDER", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(4, 0), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(4, 1), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(4, 2), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(4, 3), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
            put("PURPLE_BOULDER", new Frame[]{
                    new FrameBuilder(spriteSheet.getSprite(7, 0), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(7, 1), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(7, 2), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(7, 3), 8)
                            .withScale(purpleFireball.this.scale)
                            .withBounds(0, 0, 16, 16)
                            .build()
            });
        }};
    }
}