package src.utilz;

public class GameConstant {

    // FPS
    public static final int FPS = 60;

    // Screen settings
    public static final int ORIGINAL_TILE_SIZE = 16;
    public static final int SCALE = 4;
    public static final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE; //48 x 48

    public static final int MAX_WORLD_COL = 200;
    public static final int MAX_WORLD_ROW = 200;

    // Game Time settings
    public static final int SEC = 60;
    public static final int DAY_MIN = 12; // In Minutes
    public static final int DAY_SEC = DAY_MIN * SEC; // In Seconds

    public final static int morning = 3 * SEC;
    public final static int midday = 4 * SEC + morning;
    public final static int evening = 2 * SEC + midday;
    public final static int night = 3 * SEC + evening;

    // Extras
    public static final int EXTRA_X = 20;
    public static final int EXTRA_Y = 20;

}
