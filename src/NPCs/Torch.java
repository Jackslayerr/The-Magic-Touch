package NPCs;

import Builders.FrameBuilder;
import Engine.GraphicsHandler;
import Engine.ImageLoader;
import GameObject.Frame;
import GameObject.ImageEffect;
import GameObject.SpriteSheet;
import Level.Enemy;
import Level.MapEntityStatus;
import Level.MapTile;
import Level.NPC;
import Level.Player;
import Utils.Point;
import Utils.Puzzle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;

// This class is for the Torch NPC
public class Torch extends NPC {
    int id;
    MapTile changeToTile;
    boolean puzzleDone = false;
    public Torch(Point location, int id) {
        super(location.x, location.y, new SpriteSheet(ImageLoader.load("torch-sprites-pixilart (4).png"), 24, 24), "Unlit");
        isInteractable = true;
        talkedToTime = -200;
        this.id = id;
        //textbox.setText("Hello!");
        // textboxOffsetX = -4;
        // textboxOffsetY = -34;
    }

    public void update(Player player) {
        // while npc is being talked to, it raises its tail up (in excitement?)
        if (talkedTo) {
            currentAnimationName = "Lit";
            idPuzzle();
            
        } else {
            currentAnimationName = "Unlit";
        }
        

        super.update(player);
    }
    @Override
    public void checkTalkedTo(Player player) {
        // TODO Auto-generated method stub
    }

    @Override
    public HashMap<String, Frame[]> loadAnimations(SpriteSheet spriteSheet) {
        return new HashMap<String, Frame[]>() {{
           put("Unlit", new Frame[] {
                   new FrameBuilder(spriteSheet.getSprite(0, 0))
                           .withScale(3)
                           .withBounds(8,8,8,14)
                           .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                           .build()
           });
            put("Lit", new Frame[] {
                    new FrameBuilder(spriteSheet.getSprite(1, 0))
                            .withScale(3)
                            .withBounds(8,8,8,14)
                            .withImageEffect(ImageEffect.FLIP_HORIZONTAL)
                            .build()
            });
        }};
    }

    @Override
    public void draw(GraphicsHandler graphicsHandler) {
        super.draw(graphicsHandler);
    }

    public void idPuzzle() {
        if (puzzleDone == false) {
            // Level One Puzzles, 1-2
            if (id == 1) {
                Puzzle.getRidOfTiles(15, 15, 14, 16, map);
                puzzleDone = true;
            } else if (id == 2) {
                Puzzle.addTiles(39, 42, 15, 15, 22, map);
                puzzleDone = true;
            } else if (id == 3) {
                Puzzle.getRidOfTiles(51, 51, 9, 11, map);
                puzzleDone = true;
            } else if (id == 4) {
                Puzzle.addTiles(58, 62, 19, 19, 22, map);
                puzzleDone = true;
            } else if (id == 5) {
                Puzzle.getRidOfTiles(86, 86, 9, 11, map);
                puzzleDone = true;
            } else if (id == 6) {
                Puzzle.getRidOfTiles(87, 87, 9, 11, map);
                puzzleDone = true;
            } else if (id == 7) {
                Puzzle.getRidOfTiles(88, 88, 9, 11, map);
                puzzleDone = true;
            } else if (id == 8) {
                Puzzle.getRidOfTiles(89, 89, 9, 11, map);
                puzzleDone = true;
            } else if (id == 9) {
                Puzzle.getRidOfTiles(90, 90, 9, 11, map);
                puzzleDone = true;
            } else if (id == 10) {
                Puzzle.getRidOfTiles(153, 168, 12, 12, map);
                puzzleDone = true;
            } else if (id == 12) {
                Puzzle.getRidOfTiles(153, 168, 19, 19, map);
                puzzleDone = true;
            } else if (id == 13) {
                Puzzle.getRidOfTiles(158, 168, 26, 26, map);
                puzzleDone = true;
            } else if (id == 14) {
                Puzzle.getRidOfTiles(157, 157, 35, 38, map);
                puzzleDone = true;
            } else if (id == 15) {
                Puzzle.getRidOfTiles(101, 104, 56, 56, map);
                puzzleDone = true;
            } else if (id == 16) {
                Puzzle.getRidOfTiles(101, 104, 55, 55, map);
                puzzleDone = true;
            } else if (id == 17) {
                Puzzle.getRidOfTiles(243, 243, 49, 52, map);
                Puzzle.addTiles(243, 243, 49, 52, 12, map);
                puzzleDone = true;
            } else if (id == 18) {
                Puzzle.getRidOfTiles(253, 253, 48, 51, map);
                Puzzle.addTiles(253, 253, 48, 51, 12, map);
                puzzleDone = true;
            }

        }
    }
}

