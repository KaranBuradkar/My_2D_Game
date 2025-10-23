package src.utilz;

public class Constants {

    // FPS
    public static final int FPS = 60;

    // Screen settings
    public static final int ORIGINAL_TILE_SIZE = 16;
    public static final int SCALE = 3;
    public static final int tileSize = ORIGINAL_TILE_SIZE * SCALE; //48 x 48

    public static final int MAX_WORLD_COL = 200;
    public static final int MAX_WORLD_ROW = 200;

    // Map settings
    public static final int MAX_MAP = 10;
    public static final int WORLD_MAP = 0;
    public static final int DUNGEON_MAP= 1;
    public static final int DEFAULT_MAP = WORLD_MAP;

    // DAY-Night cycle
    public final static int DAY_MODE = 0;
    public final static int NIGHT_MODE = 1;

    public static final int DAY_MIN = 12; // In Minutes
    public static final int DAY_SEC = DAY_MIN * 60; // In Seconds
    public static final int SEC = 60;

    public final static int morning = 3 * SEC;
    public final static int midday = 4 * SEC + morning;
    public final static int evening = 2 * SEC + midday;
    public final static int night = 3 * SEC + evening;

    // Game state settings
    public static final int loadingState = -1;
    public static final int titleState = 0;
    public static final int playState = 1;
    public static final int pauseState = 2;
    public static final int dialogueState = 3;
    public static final int characterState = 4;
    public static final int optionState = 5;

    // Extras
    public static final int EXTRA_X = 20;
    public static final int EXTRA_Y = 20;

}
