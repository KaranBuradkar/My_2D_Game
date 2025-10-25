package src.resource.paths;

public class GameFilePath {
    private static final String prePath = "res/";
    public static final String configFile = prePath + "config/config.text";

    public static class Map {
        // Maps Files
        public static final String worldMapTxt = "/res/maps/worldMap000.txt";
        public static final String dungeonMapTxt = "/res/maps/dungeonMap03.txt";
        public static final String villageMapTxt = "/res/maps/village_map.txt";

        // Tile Data
        public static final String open_world_tiles_collision = "/res/tiles/sheets/open_world_tiles_collision.txt";
        public static final String dungeon_tiles_collision = "/res/tiles/sheets/dungeon_tiles_collision.txt";
        public static final String village_tiles_collision = "/res/tiles/sheets/village_tiles_collision.txt";
    }
}
