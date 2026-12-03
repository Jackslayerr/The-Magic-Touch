
package Game;

import Engine.DefaultScreen;
import Engine.GraphicsHandler;
import Engine.Screen;
import Engine.BackgroundMusic;
import Level.Map;
import Screens.CreditsScreen;
import Screens.MenuScreen;
import Screens.CutsceneScreen;
import Screens.PlayLevelScreen;
import Maps.LevelFourMap;
import Maps.LevelOneMap;
import Maps.LevelTwoMap;
import Maps.LevelThreeMap;
import Maps.LevelFiveMap;

public class ScreenCoordinator extends Screen {

    protected Screen currentScreen = new DefaultScreen();

    protected GameState gameState;
    protected GameState previousGameState;
    protected Map level;
    protected String backgroundImageFile;

    protected int destinationLevel = 5;
    protected BackgroundMusic backgroundMusic;

    public int getDestinationLevel() {
        return destinationLevel;
    }

    public void setDestinationLevel(int destinationLevel) {
        this.destinationLevel = destinationLevel;
    }

    public GameState getGameState() {
        return gameState;
    }

    private boolean musicPlaying = true;

    public void setGameState(GameState gameState) {
        this.gameState = gameState;

        if (gameState == GameState.LEVEL && backgroundMusic != null) {
            backgroundMusic.stop();
            musicPlaying = false;
        }

        if (gameState == GameState.MENU && !musicPlaying) {
            backgroundMusic = new BackgroundMusic();
            backgroundMusic.loadMusic("/Audio/The_Magic_Touch.wav");
            backgroundMusic.play();
            backgroundMusic.loop();
            musicPlaying = true;
        }
    }

    @Override
    public void initialize(Map level, String backgroundImageFile) {
        this.level = level;
        this.backgroundImageFile = backgroundImageFile;
        this.destinationLevel = 1;
        this.previousGameState = null;
        this.gameState = GameState.MENU;

        backgroundMusic = new BackgroundMusic();
        backgroundMusic.loadMusic("/Audio/The_Magic_Touch.wav");
        backgroundMusic.play();
        backgroundMusic.loop();
    }

    @Override
    public void update() {
        do {
            if (previousGameState != gameState) {
                switch (gameState) {

                    case MENU:
                        currentScreen = new MenuScreen(this);
                        currentScreen.initialize(level, "menu-screen.png");
                        break;

                    case CUTSCENE:
                        currentScreen = new CutsceneScreen(this);
                        currentScreen.initialize(level, "menu-screen.png");
                        break;

                    case LEVEL:
                        currentScreen = new PlayLevelScreen(this);

                        switch (destinationLevel) {
                            case 1:
                                currentScreen.initialize(
                                    new LevelOneMap(),
                                    "game-background-level1.png"
                                );
                                break;

                            case 2:
                                currentScreen.initialize(
                                    new LevelTwoMap(),
                                    "game-background-level2.png"
                                );
                                break;

                            case 3:
                                currentScreen.initialize(
                                    new LevelThreeMap(),
                                    "game-background-level3.png"
                                );
                                break;

                            case 4:
                                currentScreen.initialize(
                                    new LevelFourMap(),
                                    "game-background-level4.png"
                                );
                                break;
                            
                            case 5:
                                currentScreen.initialize(
                                    new LevelFiveMap(),
                                    "game-background-level5.png"
                                );
                                break;

                            default:
                                destinationLevel = 1;
                                currentScreen.initialize(
                                    new LevelOneMap(),
                                    "game-background-level1.png"
                                );
                                break;
                        }
                        break;

                    case CREDITS:
                        currentScreen = new CreditsScreen(this);
                        break;
                }
            }

            previousGameState = gameState;
            currentScreen.update();

        } while (previousGameState != gameState);
    }

    @Override
    public void draw(GraphicsHandler graphicsHandler) {
        currentScreen.draw(graphicsHandler);
    }
}
