package Enemies;

import Builders.FrameBuilder;
import Engine.GraphicsHandler;
import Engine.ImageLoader;
import GameObject.Frame;
import GameObject.ImageEffect;
import GameObject.SpriteSheet;
import Level.Enemy;
import Level.MapEntity;
import Level.MapEntityStatus;
import Level.Player;
import Level.TileType;
import Utils.AirGroundState;
import Utils.Direction;
import Utils.Point;
import Utils.Puzzle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;

public class Maldor extends Enemy {
    private float movementSpeed = 1.5f;
    private Direction startFacingDirection;
    public Direction facingDirection;
    private AirGroundState airGroundState;
    private float xMove = 1.0f;
    private float yMove = 1.0f;
    private int moveCooldown = 0;
    private boolean justAttacked;
    private int dashAmount = 5;
    private boolean barrage = false;
    private int barrageCooldown = 20;
    private boolean barrageActive = false;
    private float health = 75.0f;
    private boolean invincible = false;
     

    public Maldor(Point location, Direction facingDirection) {
        super(location.x, location.y, new SpriteSheet(ImageLoader.load("maldorBase200by483.png"), 200, 483), "WALK_LEFT");
        this.startFacingDirection = facingDirection;
        this.initialize();
        canBePushed = false;
    }

    @Override
    public void initialize() {
        super.initialize();
        facingDirection = startFacingDirection;
        if (facingDirection == Direction.RIGHT) {
            currentAnimationName = "WALK_RIGHT";
        } else if (facingDirection == Direction.LEFT) {
            currentAnimationName = "WALK_LEFT";
        }
        airGroundState = AirGroundState.GROUND;
    }


    @Override
    public void update(Player player) {
        super.update(player);
        if (moveCooldown == 0 && justAttacked == false) {
            if (dashAmount != 0) {
                dashAttack(player);
                dashAmount -= 1;
            } else {
                //facingDirection = Puzzle.randomDirection();
                facingDirection = Direction.UP;
                switch (facingDirection) {
                    case Direction.RIGHT:
                        dashToPoint(map.getMapTile(8, 192).getLocation());
                        barrage = true;
                        break;
                    case Direction.LEFT:
                        dashToPoint(map.getMapTile(27, 192).getLocation());
                        barrage = true;
                        break;
                    case Direction.UP:
                        dashToPoint(map.getMapTile(17, 198).getLocation());
                        barrage = true;
                        break;
                    case Direction.DOWN:
                        dashToPoint(map.getMapTile(17, 186).getLocation());
                        barrage = true;
                        break;
                    default:
                        break;
                }
            }
        } else if (moveCooldown == 0 && justAttacked == true) {
            if (barrage == true) {
                xMove = 0;
                yMove = 0;
                moveCooldown = 420;
                barrageActive = true;
                barrageCooldown = 20;
            } else {
                xMove = 0;
                yMove = 0;
                moveCooldown = 30;
                justAttacked = false;
            }
        }
        moveX(xMove);
        moveY(yMove);
        moveCooldown -= 1;
        if (barrageActive) {
            invincible = true;
            barrageCooldown -= 1;
            if (barrageCooldown <= 0) {
                purpleBallBarrage();
            }
            if (moveCooldown == 0) {
                dashAmount = 5;
                justAttacked = true;
                barrage = false;
                barrageActive = false;
            }
        } else {
            invincible = false;
        }
        ArrayList<Enemy> enemies = map.getEnemies();
        for (Enemy enemy : enemies) {
            if (this.intersects(enemy)) {
                if (enemy instanceof Fireball) {
                    takeDamage(1.0f, false);
                    enemy.setMapEntityStatus(MapEntityStatus.REMOVED);
                } else if (enemy instanceof Lightning) {
                    takeDamage(0.25f, false);
                }
            } 
        }
    }
    public void dashToPoint(Point target) {
        moveCooldown = 60;
        justAttacked = true;
        
        float myCenterX = getBounds().getX1() + getBounds().getWidth() / 2f;
        float myCenterY = getBounds().getY1() + getBounds().getHeight() / 2f;
        float tileCenterX = target.x + 48 / 2f;
        float tileCenterY = target.y + 48 / 2f;

        xMove = (tileCenterX - myCenterX) / 60;
        yMove = (tileCenterY - myCenterY) / 60;
    }

    
    public void dashAttack(Player player) {
        moveCooldown = 60;
        justAttacked = true;

        float playerCenterX = player.getBounds().getX1() + player.getBounds().getWidth() / 2f;
        float playerCenterY = player.getBounds().getY1() + player.getBounds().getHeight() / 2f;
        float myCenterX = getBounds().getX1() + getBounds().getWidth() / 2f;
        float myCenterY = getBounds().getY1() + getBounds().getHeight() / 2f;

        xMove = (playerCenterX - myCenterX) / 90;
        yMove = (playerCenterY - myCenterY) / 90;
    }

    public void purpleBallBarrage() {
        int randomNum = (int)(Math.random() * (16)) + 1;
        switch (randomNum) {
            case (1):
                map.addEnemy(new purpleFireball(map.getMapTile(10,198).getLocation(), Direction.UP, this));
                break;
            case (2):
                map.addEnemy(new purpleFireball(map.getMapTile(14,198).getLocation(), Direction.UP, this));
                break;
            case (3):
                map.addEnemy(new purpleFireball(map.getMapTile(18,198).getLocation(), Direction.UP, this));
                break;
            case (4):
                map.addEnemy(new purpleFireball(map.getMapTile(21,198).getLocation(), Direction.UP, this));
                break;
            case (5):
                map.addEnemy(new purpleFireball(map.getMapTile(25,198).getLocation(), Direction.UP, this));
                break;
            case (6):
                map.addEnemy(new purpleFireball(map.getMapTile(10,186).getLocation(), Direction.DOWN, this));
                break;
            case (7):
                map.addEnemy(new purpleFireball(map.getMapTile(14,186).getLocation(), Direction.DOWN, this));
                break;
            case (8):
                map.addEnemy(new purpleFireball(map.getMapTile(18,186).getLocation(), Direction.DOWN, this));
                break;
            case (9):
                map.addEnemy(new purpleFireball(map.getMapTile(21,186).getLocation(), Direction.DOWN, this));
                break;
            case (10):
                map.addEnemy(new purpleFireball(map.getMapTile(25,186).getLocation(), Direction.DOWN, this));
                break;
            case (11):
                map.addEnemy(new purpleFireball(map.getMapTile(8,188).getLocation(), Direction.RIGHT, this));
                break;
            case (12):
                map.addEnemy(new purpleFireball(map.getMapTile(8,193).getLocation(), Direction.RIGHT, this));
                break;
            case (13):
                map.addEnemy(new purpleFireball(map.getMapTile(8,197).getLocation(), Direction.RIGHT, this));
                break;
            case (14):
                map.addEnemy(new purpleFireball(map.getMapTile(27,188).getLocation(), Direction.LEFT, this));
                break;
            case (15):
                map.addEnemy(new purpleFireball(map.getMapTile(27,193).getLocation(), Direction.LEFT, this));
                break;
            case (16):
                map.addEnemy(new purpleFireball(map.getMapTile(27,197).getLocation(), Direction.LEFT, this));
                break;
            default:
                break;
        }
        barrageCooldown = 40;
    }

    public void takeDamage(float damage, boolean Override) {
        if (invincible == false) {
            health = health - damage;
        } else if (Override) {
            health = health - damage;
        }
    }


    // @Override
    // public void draw(GraphicsHandler graphicsHandler) {
    //     super.draw(graphicsHandler);
    //     drawBounds(graphicsHandler, new Color(255, 0, 0, 100));
    // }

    

    

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
            put("WALK_LEFT", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 0), 60)
                            .withScale(1f)
                            .withBounds(40, 140, 140, 220)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 1), 60)
                            .withScale(1f)
                            .withBounds(40, 140, 140, 220)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 2), 60)
                            .withScale(1f)
                            .withBounds(40, 140, 140, 220)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 3), 60)
                            .withScale(1f)
                            .withBounds(40, 140, 140, 220)
                            .build()
            });

            put("WALK_RIGHT", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 0), 60)
                            .withScale(1f)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(40, 140, 140, 220)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 1), 60)
                            .withScale(1f)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(40, 140, 140, 220)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 2), 60)
                            .withScale(1f)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(40, 140, 140, 220)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 3), 60)
                            .withScale(1f)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .withBounds(40, 140, 140, 220)
                            .build()
              });
        }};
    }
}
