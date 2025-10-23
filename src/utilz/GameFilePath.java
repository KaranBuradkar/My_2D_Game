package src.utilz;

public class GameFilePath {
    private static final String prePath = "res/";
    public static final String configFile = prePath + "config/config.text";

    public static class Map {
        public static final String open_world_tiles_collision = "/res/tiles/sheets/open_world_tiles_collision.txt";
        public static final String dungeon_tiles_collision = "/res/tiles/sheets/dungeon_tiles_collision.txt";
    };
}
