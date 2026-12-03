package Enemies;

import Builders.FrameBuilder;
import Engine.GraphicsHandler;
import Engine.ImageLoader;
import GameObject.Frame;
import GameObject.ImageEffect;
import GameObject.SpriteSheet;
import Level.Enemy;
import Level.Player;
import Utils.Point;

import java.util.HashMap;

// A huge version of the WheelEnemy for the level four hallway escape sequence.
// Differences from WheelEnemy:
//  - scaled up so its hitbox exactly fills the hallway (7 tiles tall)
//  - rolls at a constant speed (60% of the player's walk speed) and can't be outrun... only outpaced by the player
//  - ignores all map collision: no gravity, passes straight through walls, never turns around
//  - invisible and harmless until the player reaches triggerX, then appears and chases to the right forever
public class GiantWheelEnemy extends Enemy {
    // hitbox of one WheelEnemy frame is 20x16 sprite pixels (offset 2,4 inside the 24x20 frame)
    // the hallway interior is 7 tiles * 48px = 336px tall, and 336 / 16 = 21
    private static final float SCALE = 21f;
    private static final float BOUNDS_OFFSET_X = 2 * SCALE;
    private static final float BOUNDS_OFFSET_Y = 4 * SCALE;

    // player walkSpeed is 3.3 (see Cat.java), so 60% of that is 1.98
    private static final float MOVEMENT_SPEED = 3.3f * 0.6f;

    private final float triggerX;
    private boolean chasing;

    // boundsTopLeft: the top-left corner of the wheel's hitbox. Pass the top-left of the hallway's
    // top interior tile (e.g. getMapTile(155, 52).getLocation()) and the wheel will fit the hallway exactly.
    // triggerX: the wheel starts rolling once the player's x position reaches this value
    public GiantWheelEnemy(Point boundsTopLeft, float triggerX) {
        super(boundsTopLeft.x - BOUNDS_OFFSET_X, boundsTopLeft.y - BOUNDS_OFFSET_Y,
                new SpriteSheet(ImageLoader.load("WheelEnemy.png"), 24, 20), "ROLL_RIGHT");
        this.triggerX = triggerX;
        // keep rolling even when it is off screen
        setIsUpdateOffScreen(true);
        this.initialize();
        canBePushed = false;
    }

    @Override
    public void initialize() {
        super.initialize();
        chasing = false;
        currentAnimationName = "ROLL_RIGHT";
    }

    @Override
    public void update(Player player) {
        if (!chasing && player.getX() >= triggerX) {
            chasing = true;
        }

        if (chasing) {
            // moveX (not moveXHandleCollision) so walls are ignored completely
            moveX(MOVEMENT_SPEED);
        }

        super.update(player);
    }

    // invisible until the chase starts
    @Override
    public void draw(GraphicsHandler graphicsHandler) {
        if (chasing) {
            super.draw(graphicsHandler);
        }
    }

    @Override
    public void touchedPlayer(Player player) {
        // harmless until the chase starts
        if (chasing) {
            super.touchedPlayer(player);
        }
    }

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
            put("ROLL_RIGHT", new Frame[] {
                    frame(spriteSheet, 0),
                    frame(spriteSheet, 1),
                    frame(spriteSheet, 2),
                    frame(spriteSheet, 3)
            });
        }};
    }

    private static Frame frame(SpriteSheet spriteSheet, int index) {
        return new FrameBuilder(spriteSheet.getSprite(0, index), 6)
                .withScale(SCALE)
                .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                .withBounds(2, 4, 20, 16)
                .build();
    }

    // being caught by the wheel means the escape failed, so it kills instantly
    @Override
    public int getDamage() {
        return 9999;
    }
}
