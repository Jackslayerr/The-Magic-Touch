package Utils;

import java.util.ArrayList;

public class CheckpointManager {
    private static final CheckpointManager instance = new CheckpointManager();
    ArrayList<Point> checkPointLists = new ArrayList<>();
    // Change This For Testing

    static int currentIndex = 2;

    private CheckpointManager() {
        checkPointLists.add(new Point(144.0f, 768.0f)); // Level 1 Start, Index 0
        checkPointLists.add(new Point(3120.0f, 864.0f)); // Level 1 Checkpoint, Index 1
        checkPointLists.add(new Point(96.0f, 2688.0f)); // Level 2 Start, Index 2
        checkPointLists.add(new Point(96.0f, 9408.0f)); // Level 3 Start, Index 3
        checkPointLists.add(new Point(3936.0f, 9408.0f)); // Level 3 Checkpoint 1, Index 4
        checkPointLists.add(new Point(8160.0f, 9024.0f)); // Level 3 Checkpoint 2, Index 5
        checkPointLists.add(new Point(48.0f, 3648.0f)); // Level 4 Start (tile 1,76), Index 6
        checkPointLists.add(new Point(3216.0f, 3168.0f)); // Level 4 Checkpoint 1 (flag at tile 66,66 -> tile 67,66), Index 7
        checkPointLists.add(new Point(6144.0f, 1584.0f)); // Level 4 Checkpoint 2 (flag at tile 127,33 -> tile 128,33), Index 8
        checkPointLists.add(new Point(9072.0f, 2784.0f)); // Level 4 Checkpoint 3 (flag at tile 188,58 -> tile 189,58), Index 9
        checkPointLists.add(new Point(4080.0f, 2688.0f)); // Level 2 Checkpoint 1 (flag at tile 84,54 -> spawn tile 85,56), Index 10
        checkPointLists.add(new Point(5904.0f, 2688.0f)); // Level 2 Checkpoint 2 (flag at tile 122,54 -> spawn tile 123,56), Index 11
        checkPointLists.add(new Point(8592.0f, 2352.0f)); // Level 2 Checkpoint 3 (flag at tile 178,47 -> spawn tile 179,49), Index 12
    }
    public static CheckpointManager getInstance() {
        return instance;
    }
    public Point getCheckPoint() {
        return checkPointLists.get(currentIndex);
    }
    public static void setIndex(int index) {
        currentIndex = index;
    }
    public static int getIndex() {
        return currentIndex;
    }
    // Back to the Level 1 start (used when a new game begins after finishing/leaving the game)
    public static void reset() {
        currentIndex = 0;
    }
    
}
