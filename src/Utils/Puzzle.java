package Utils;
import Level.Map;
import Level.MapTile;

public class Puzzle {
    public static void getRidOfTiles(int x1, int x2, int y1, int y2, Map map) {
        MapTile changeToTile = map.getMapTile(0, 0);
        for (int i=y1;i<y2+1;i++) {
            for (int j=x1;j<x2+1;j++) {
                map.setMapTile(j, i, changeToTile);
            }
        }
    }
    public static void addTiles(int x1, int x2, int y1, int y2, int tileNum, Map map) {
        MapTile currentTile;
        MapTile tileBuilt;
        for (int i=y1;i<y2+1;i++) {
            for (int j=x1;j<x2+1;j++) {
                currentTile = map.getMapTile(j, i);
                tileBuilt = map.getTileset().getTile(tileNum).build(currentTile.getX(), currentTile.getY());
                tileBuilt.setMap(map);
                map.setMapTile(j, i, tileBuilt);
            }
        }

    }
    public static Direction randomDirection() {
        int randomDirection = (int)(Math.floor(Math.random() * 4) + 1);
        switch (randomDirection) {
            case 1:
                return Direction.RIGHT;
            case 2:
                return Direction.LEFT;
            case 3:
                return Direction.UP;
            case 4:
                return Direction.DOWN;
            default:
                return Direction.RIGHT;
        }
    }
}
