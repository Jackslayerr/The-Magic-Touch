package EnhancedMapTiles;

import Utils.Point;
import Utils.Puzzle;

import java.util.HashMap;


import Builders.FrameBuilder;
import Enemies.Spike;
import Engine.ImageLoader;
import GameObject.Frame;
import GameObject.SpriteSheet;
import Level.*;

public class FloorSpikes extends EnhancedMapTile {
    public int startx = 384;
    public int endx = 1296;
    public int cooldown = 600;
    public int blinkCount = 180;
    public int spikeDuration = 600;
    public boolean spikesOn = false;

    public FloorSpikes(Point location) {
        super(location.x, location.y, new SpriteSheet(ImageLoader.load("Spike_floor.png"), 320, 16), TileType.PASSABLE);
    }
    
    @Override 
    public void update(Player player) {
        super.update(player);
        if (cooldown != 0) {
            cooldown -= 1;
        } else {
            if (blinkCount == 0 && spikesOn == false) {
                currentAnimationName = "DEFAULT";
                for (int i=8;i<((endx)/48)+1;i++) {
                    Point spawn = new Point(i*48, 9504);
                    map.addEnemy(new Spike(spawn));
                }
                spikesOn = true;
            } else if (blinkCount != 0 && spikesOn == false) {
                currentAnimationName = "BLINK";
                blinkCount -= 1;
            } else {
                if (spikeDuration != 0) {
                    spikeDuration -= 1;
                } else {
                    for (Enemy enemy : map.getEnemies()) {
                        if (enemy instanceof Spike) {
                            enemy.setMapEntityStatus(MapEntityStatus.REMOVED);
                        }
                    }
                    spikesOn = false;
                    cooldown = 600;
                    spikeDuration = 600;
                    blinkCount = 180;
                }
            }
        }

    }

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
                put("DEFAULT", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 0), 0)
                            .withScale(3)
                            .withBounds(0, 0, 320, 16)
                            .build(),
                });
                put("BLINK", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 0), 30)
                            .withScale(3)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                    new FrameBuilder(spriteSheet.getSprite(0, 1), 30)
                            .withScale(3)
                            .withBounds(0, 0, 16, 16)
                            .build(),
                });
            }
        };}

}
