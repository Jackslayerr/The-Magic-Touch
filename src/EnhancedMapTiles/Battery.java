package EnhancedMapTiles;

import Builders.FrameBuilder;
import Engine.ImageLoader;
import GameObject.Frame;
import GameObject.SpriteSheet;
import Level.EnhancedMapTile;
import Level.Player;
import Level.TileType;
import Screens.PlayLevelScreen;
import Utils.Point;
import Enemies.Lightning;
import Level.Enemy;


import java.util.HashMap;

public class Battery extends EnhancedMapTile {

    public Battery(Point location) {
        super(location.x, location.y - 16, new SpriteSheet(ImageLoader.load("Battery.png"), 16, 32), TileType.PASSABLE);
    }

    @Override
    public void update(Player player) {
        super.update(player);

        for (Enemy enemy : map.getEnemies()) {
            if (enemy instanceof Lightning && (this.intersects(enemy) || this.touching(enemy))) {
                PlayLevelScreen.batteryTimerRunning = true;
                currentAnimationName = "CHECKED";
            }
        }

        if (PlayLevelScreen.batteryTimerRunning == false) {
            currentAnimationName = "DEFAULT";
        }
    }

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
                put("DEFAULT", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 0), 0)
                            .withScale(2.5f)
                            .withBounds(0, 0, 16, 32)
                            .build()
                });
                put("CHECKED", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 1), 0)
                            .withScale(2.5f)
                            .withBounds(0, 0, 16, 32)
                            .build()
                });
            }
        };
    
}}