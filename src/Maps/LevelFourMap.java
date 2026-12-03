
package Maps;

import Level.*;
import NPCs.*;
import Enemies.*;
import EnhancedMapTiles.*;
import Tilesets.JungleTileset;
import Utils.CheckpointManager;
import Utils.Direction;
import Utils.Point;

import java.util.ArrayList;

public class LevelFourMap extends Map {

    public LevelFourMap() {
        super("level_four_map.txt", new JungleTileset());

        // Level 4 uses checkpoint indexes 6 (start) through 9. If we arrive here with an index
        // from another level (or a stale one), fall back to the level 4 start.
        int index = CheckpointManager.getIndex();
        if (index < 6 || index > 9) {
            CheckpointManager.setIndex(6);
        }
        this.playerStartPosition = CheckpointManager.getInstance().getCheckPoint();

        //test
        //this.playerStartPosition = getMapTile(180,57).getLocation();
    }

    @Override
    public ArrayList<Enemy> loadEnemies() {
        ArrayList<Enemy> enemies = new ArrayList<>();

        // Poison Spore Plant
        /*SporePlant sporePlant1 = new SporePlant(
            getMapTile(19, 95).getLocation()

        );

        enemies.add(sporePlant1); */

        // Wheel Enemy
        /*WheelEnemy wheel1 = new WheelEnemy(
            getMapTile(10, 96).getLocation(),
            Direction.LEFT
        );

        enemies.add(wheel1); */

        // Stone Golem
        /*StoneGolem golem = new StoneGolem(
            getMapTile(46, 96).getLocation(),
            Direction.LEFT
        );

        enemies.add(golem); */

        WheelEnemy wheel1 = new WheelEnemy(
            getMapTile(45, 75).getLocation(),
            Direction.RIGHT
        );

        enemies.add(wheel1);

        for (int i = 0; i < 4; i++) {
            Spike spike = new Spike(getMapTile(49 + i, 76).getLocation());
            enemies.add(spike);
        }

        StoneGolem golem1 = new StoneGolem(
            getMapTile(25, 76).getLocation(),
            Direction.LEFT
        );

        enemies.add(golem1);

        WheelEnemy wheel2 = new WheelEnemy(
            getMapTile(95, 60).getLocation(),
            Direction.RIGHT
        );

        enemies.add(wheel2);

        WheelEnemy wheel3 = new WheelEnemy(
            getMapTile(107, 60).getLocation(),
            Direction.RIGHT
        );

        enemies.add(wheel3);

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(101 + i, 44).getLocation());
            enemies.add(spike);
        }

        WheelEnemy wheel4 = new WheelEnemy(
            getMapTile(104, 35).getLocation(),
            Direction.RIGHT
        );

        enemies.add(wheel4);

        StoneGolem golem2 = new StoneGolem(
            getMapTile(108, 33).getLocation(),
            Direction.LEFT
        );

        enemies.add(golem2);

        SporePlant sporePlant1 = new SporePlant(
            getMapTile(139, 25).getLocation()
        );

        enemies.add(sporePlant1);

        SporePlant sporePlant2 = new SporePlant(
            getMapTile(146, 22).getLocation()
        );

        enemies.add(sporePlant2);

        for (int i = 0; i < 3; i++) {
            Spike spike = new Spike(getMapTile(136 + i, 28).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(141 + i, 27).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(150 + i, 26).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(148 + i, 30).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(150 + i, 34).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 4; i++) {
            Spike spike = new Spike(getMapTile(148 + i, 38).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(153 + i, 40).getLocation());
            enemies.add(spike);
        }

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(153 + i, 47).getLocation());
            enemies.add(spike);
        }

        WheelEnemy wheel5 = new WheelEnemy(
            getMapTile(140, 48).getLocation(),
            Direction.LEFT
        );

        enemies.add(wheel5);

        WheelEnemy wheel6 = new WheelEnemy(
            getMapTile(131, 60).getLocation(),
            Direction.RIGHT
        );

        enemies.add(wheel6);

        WheelEnemy wheel7 = new WheelEnemy(
            getMapTile(143, 60).getLocation(),
            Direction.LEFT
        );

        enemies.add(wheel7);

        SporePlant sporePlant3 = new SporePlant(
            getMapTile(138, 57).getLocation()
        );

        enemies.add(sporePlant3);

        GiantWheelEnemy giantWheel = new GiantWheelEnemy(
            getMapTile(180, 52).getLocation(),
            getMapTile(195, 52).getLocation().x
        );

        enemies.add(giantWheel);

        for (int i = 0; i < 2; i++) {
            Spike spike = new Spike(getMapTile(206 + i, 56).getLocation());
            enemies.add(spike);
        }

        StoneGolem golem3 = new StoneGolem(
            getMapTile(238, 58).getLocation(),
            Direction.LEFT
        );

        enemies.add(golem3);

        WheelEnemy wheel8 = new WheelEnemy(
            getMapTile(237, 52).getLocation(),
            Direction.RIGHT
        );

        enemies.add(wheel8);

        return enemies;

    }

    @Override
    public ArrayList<EnhancedMapTile> loadEnhancedMapTiles() {
        ArrayList<EnhancedMapTile> enhancedMapTiles = new ArrayList<>();

        /*Battery battery1 = new Battery(
            getMapTile(3, 94).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(battery1); */

        /*BatteryBlock batteryBlock1 = new BatteryBlock(
            getMapTile(5, 96).getLocation()
        );
        
        enhancedMapTiles.add(batteryBlock1); */

        /*MawtrapSpawner mawtrapSpawner1 = new MawtrapSpawner(
            getMapTile(6, 97).getLocation(),
            true,
            0
        );

        enhancedMapTiles.add(mawtrapSpawner1);/* */

        /*MawtrapHorizontalSpawner horizontalMawtrap1 =
            new MawtrapHorizontalSpawner(
                getMapTile(18, 90).getLocation(),
                false
            );

        enhancedMapTiles.add(horizontalMawtrap1);/* */

        /*MudTile mudTile1 = new MudTile(
            getMapTile(7, 97).getLocation()
        );

        enhancedMapTiles.add(mudTile1);/* */

        VineSprout vineSprout1 = new VineSprout(
            getMapTile(61, 72).getLocation().subtractY(16)
        );

        enhancedMapTiles.add(vineSprout1);

        for (int i = 0; i < 3; i++) {
            MudTile mudTile = new MudTile(getMapTile(67 + i, 67).getLocation());
            enhancedMapTiles.add(mudTile);
        }

        for (int i = 0; i < 3; i++) {
            MudTile mudTile = new MudTile(getMapTile(73 + i, 67).getLocation());
            enhancedMapTiles.add(mudTile);
        }

        for (int i = 0; i < 3; i++) {
            MudTile mudTile = new MudTile(getMapTile(79 + i, 67).getLocation());
            enhancedMapTiles.add(mudTile);
        }

        BurnableVine burnableVine1 = new BurnableVine(
            getMapTile(87, 63).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine1);

        for (int i = 0; i < 18; i = i + 6) {
            MawtrapSpawner mawtrapSpawner = new MawtrapSpawner(getMapTile(89 + i, 67).getLocation(), true, 0);
            enhancedMapTiles.add(mawtrapSpawner);
        }

        BurnableVine burnableVine2 = new BurnableVine(
            getMapTile(93, 57).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine2);

        BurnableVine burnableVine3 = new BurnableVine(
            getMapTile(109, 57).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine3);

        BurnableVine burnableVine4 = new BurnableVine(
            getMapTile(97, 57).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine4);

        BurnableVine burnableVine5 = new BurnableVine(
            getMapTile(105, 57).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine5);

        Battery battery1 = new Battery(
            getMapTile(108, 53).getLocation().subtractY(16)
        );

        enhancedMapTiles.add(battery1);

        Battery battery2 = new Battery(
            getMapTile(110,43).getLocation().subtractY(16).subtractX(-32)
        );

        enhancedMapTiles.add(battery2);

        for (int i = 0; i < 2; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(111 + i, 52).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(108 + i, 50).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(111 + i, 48).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 4; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(109 + i, 44).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 3; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(104 + i, 44).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 3; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(97 + i, 44).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 3; i = i + 1) {
            BatteryBlock batteryBlock = new BatteryBlock(
            getMapTile(93 + i, 42).getLocation()
            );
            enhancedMapTiles.add(batteryBlock);
        }

        Battery battery3 = new Battery(
            getMapTile(106,33).getLocation().subtractY(16).subtractX(0)
        );

        enhancedMapTiles.add(battery3);

        BatteryBlock batteryBlock1 = new BatteryBlock(
            getMapTile(100, 35).getLocation()
        );

        enhancedMapTiles.add(batteryBlock1);

        BurnableVine burnableVine6 = new BurnableVine(
            getMapTile(114, 32).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine6);

        for (int i = 0; i < 3; i = i + 1) {
            MawtrapHorizontalSpawner mawtrapHorizontalSpawner = new MawtrapHorizontalSpawner(getMapTile(136, 31 + i).getLocation(), false);
            enhancedMapTiles.add(mawtrapHorizontalSpawner);
        }

        for (int i = 0; i < 2; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(150 + i, 25).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(148 + i, 29).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(150 + i, 33).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 4; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(148 + i, 37).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        Battery battery4 = new Battery(
            getMapTile(149,20).getLocation().subtractY(0).subtractX(-16)
        );

        enhancedMapTiles.add(battery4);

        Trigger trigger4 = new Trigger(getMapTile(156, 38).getLocation(), 4, 0, 0, 48, 16, this);
        enhancedMapTiles.add(trigger4);

        MawtrapHorizontalSpawner mawtrapHorizontalSpawner1 = new MawtrapHorizontalSpawner(getMapTile(129, 48).getLocation(), true);
        enhancedMapTiles.add(mawtrapHorizontalSpawner1);

        MawtrapHorizontalSpawner mawtrapHorizontalSpawner2 = new MawtrapHorizontalSpawner(getMapTile(144, 48).getLocation(), false);
        enhancedMapTiles.add(mawtrapHorizontalSpawner2);

        for (int i = 0; i < 3; i++) {
            MudTile mudTile = new MudTile(getMapTile(133 + i, 49).getLocation());
            enhancedMapTiles.add(mudTile);
        }

        for (int i = 0; i < 3; i++) {
            MudTile mudTile = new MudTile(getMapTile(138 + i, 49).getLocation());
            enhancedMapTiles.add(mudTile);
        }

        BurnableVine burnableVine7 = new BurnableVine(
            getMapTile(126, 55).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine7);

        BurnableVine burnableVine8 = new BurnableVine(
            getMapTile(147, 55).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine8);

        BurnableVine burnableVine9 = new BurnableVine(
            getMapTile(163, 55).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine9);

        Battery battery5 = new Battery(
            getMapTile(146,53).getLocation().subtractY(-16).subtractX(-4)
        );

        enhancedMapTiles.add(battery5);

        for (int i = 0; i < 15; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(148 + i, 59).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        Battery battery6 = new Battery(
            getMapTile(211,56).getLocation().subtractY(16).subtractX(0)
        );

        enhancedMapTiles.add(battery6);

        for (int i = 0; i < 5; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(214 + i, 56).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(214 + i, 53).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(217 + i, 51).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 4; i = i + 2) {
            BurnableVine burnableVine = new BurnableVine(getMapTile(219 + i, 48).getLocation());
            enhancedMapTiles.add(burnableVine);
        }

        for (int i = 0; i < 4; i = i + 2) {
            BurnableVine burnableVine = new BurnableVine(getMapTile(225 + i, 52).getLocation());
            enhancedMapTiles.add(burnableVine);
        }

        BurnableVine burnableVine10 = new BurnableVine(
            getMapTile(231, 49).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine10);

        BurnableVine burnableVine11 = new BurnableVine(
            getMapTile(231, 55).getLocation().subtractY(0)
        );

        enhancedMapTiles.add(burnableVine11);

        MawtrapHorizontalSpawner mawtrapHorizontalSpawner3 = new MawtrapHorizontalSpawner(getMapTile(246, 61).getLocation(), false);
        enhancedMapTiles.add(mawtrapHorizontalSpawner3);

        VineSprout vineSprout2 = new VineSprout(
            getMapTile(250, 56).getLocation().subtractY(16)
        );

        enhancedMapTiles.add(vineSprout2);

        for (int i = 0; i < 3; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(257 + i, 59).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 3; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(261 + i, 57).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        for (int i = 0; i < 2; i++) {
            BatteryBlock batteryBlock = new BatteryBlock(getMapTile(267 + i, 59).getLocation());
            enhancedMapTiles.add(batteryBlock);
        }

        Battery battery7 = new Battery(
            getMapTile(258,55).getLocation().subtractY(16).subtractX(0)
        );

        enhancedMapTiles.add(battery7);


        // Checkpoint flags (the tile above the ground; respawn point is one tile in front, see CheckpointManager)
        Checkpoint checkpoint1 = new Checkpoint(getMapTile(66, 66).getLocation().subtractY(72), 16, 16, this, 7);
        enhancedMapTiles.add(checkpoint1);

        Checkpoint checkpoint2 = new Checkpoint(getMapTile(127, 33).getLocation().subtractY(72), 16, 16, this, 8);
        enhancedMapTiles.add(checkpoint2);

        Checkpoint checkpoint3 = new Checkpoint(getMapTile(188, 58).getLocation().subtractY(72), 16, 16, this, 9);
        enhancedMapTiles.add(checkpoint3);

        //end sequence
        LevelFourEnd levelFourEnd = new LevelFourEnd(getMapTile(280, 58).getLocation());
        enhancedMapTiles.add(levelFourEnd);

        return enhancedMapTiles;
    }

    @Override
    public ArrayList<NPC> loadNPCs() {
        ArrayList<NPC> npcs = new ArrayList<>();

        Sign sign1 = new Sign(
                getMapTile(5, 76).getLocation().subtractY(13),
                "You have now gained the Earth Hand!"
                + "\n" + "Press V to make a platform underneath you!"
        );

        npcs.add(sign1);

        Sign sign2 = new Sign(
                getMapTile(17,76 ).getLocation().subtractY(13),
                "Hmmm none of our elements beat rock...."
                + "\n" + "If only there was a way to knock the rock back at him"
        );

        npcs.add(sign2);

        Sign sign3 = new Sign(
                getMapTile(44, 72).getLocation().subtractY(13),
                "Watch out for the rolling log!"
        );

        npcs.add(sign3);

        Sign sign6 = new Sign(
                getMapTile(58, 72).getLocation().subtractY(13),
                "This plant looks like it needs a little water"
        );

        npcs.add(sign6);

        Sign sign4 = new Sign(
                getMapTile(65,66 ).getLocation().subtractY(13),
                "Watch out for the mud on the ground!"
                + "\n" + "If you step in it, your feet will be stuck" + "\n" + "and you can't jump free!"
        );

        npcs.add(sign4);

        Sign sign5 = new Sign(
                getMapTile(83, 66).getLocation().subtractY(13),
                "We need to get through the vine."
                        + "\n" + "But be careful, the Maw Plants on the other side"
                + "\n" + "can't be beaten."

        );

        npcs.add(sign5);

        Sign sign7 = new Sign(
                getMapTile(105,53 ).getLocation().subtractY(13),
                "This battery could use a charge"
        );

        npcs.add(sign7);

        Sign sign8 = new Sign(
                getMapTile(130,33 ).getLocation().subtractY(13),
                "Watch out for the Spore Plants above!"
                        + "\n" + "They take 3 hits before they burn up"
        );

        npcs.add(sign8);

        Sign sign9 = new Sign(
                getMapTile(186, 58).getLocation().subtractY(13),
                "RUNNN!!!!!!!"
                        + "\n" + "GIANT LOG!!!!"
        );

        npcs.add(sign9);

        Sign sign10 = new Sign(
                getMapTile(282,58 ).getLocation().subtractY(13),
                "WOW... That was crazy..."
                        + "\n" + "Who would gigant-ofy that log?"
                        + "\n" + "This is the work of pure evil."
        );

        npcs.add(sign10);


        Torch torch15 = new Torch(
                getMapTile(91, 60).getLocation().subtractY(13),
                15
        );

        npcs.add(torch15);

        Torch torch16 = new Torch(
                getMapTile(111, 60).getLocation().subtractY(13),
                16
        );

        npcs.add(torch16);

        Torch torch17 = new Torch(
                getMapTile(240, 49).getLocation().subtractY(13),
                17
        );

        npcs.add(torch17);

        Torch torch18 = new Torch(
                getMapTile(247, 50).getLocation().subtractY(13),
                18
        );

        npcs.add(torch18);

        return npcs;
    }
}
