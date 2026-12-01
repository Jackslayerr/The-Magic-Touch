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

import java.util.HashMap;

// This class is for the end level gold box tile
// when the player touches it, it will tell the player that the level has been completed
public class BatteryBlock extends EnhancedMapTile {

    public BatteryBlock(Point location) {
        super(location.x, location.y, new SpriteSheet(ImageLoader.load("BatteryBlocks.png"), 16, 16), TileType.NOT_PASSABLE);
    }

    @Override
    public void update(Player player) {
        super.update(player);
        if (PlayLevelScreen.batteryTimerRunning) {
            currentAnimationName = "Activated";
            tileType = TileType.NOT_PASSABLE;
        } else {
            currentAnimationName = "DEFAULT";
            tileType = TileType.PASSABLE;
        }
    }  

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
            put("Activated", new Frame[] {
                new FrameBuilder(spriteSheet.getSprite(0, 1), 0)
                        .withScale(3)
                        .withBounds(0, 0, 16, 16)
                        .build()
            });

                put("DEFAULT", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(0, 0), 0)
                            .withScale(3)
                            .withBounds(0, 0, 16, 16)
                            .build()
                });
            }
        };
    
}}