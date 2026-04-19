package src.storage;

public class TxtStorage {

    private static int[][] openWorldMap;
    private static int[][] dungeonMap;
    private static int[][] villageMap;

    private static int[][] config;

    private static boolean[] openWorldTilesCollision;
    private static boolean[] dungeonTilesCollision;
    private static boolean[] villageTilesCollision;

    public static void setOpenWorldMap(int[][] openWorldMap) {
        TxtStorage.openWorldMap = openWorldMap;
    }

    public static void setDungeonMap(int[][] dungeonMap) {
        TxtStorage.dungeonMap = dungeonMap;
    }

    public static void setVillageMap(int[][] villageMap) {
        TxtStorage.villageMap = villageMap;
    }

    public static void setConfig(int[][] config) {
        TxtStorage.config = config;
    }

    public static void setOpenWorldTilesCollision(boolean[] openWorldTilesCollision) {
        TxtStorage.openWorldTilesCollision = openWorldTilesCollision;
    }

    public static int[][] getOpenWorldMap() {
        return openWorldMap;
    }

    public static int[][] getDungeonMap() {
        return dungeonMap;
    }

    public static int[][] getVillageMap() {
        return villageMap;
    }

    public static int[][] getConfig() {
        return config;
    }

    public static boolean[] getOpenWorldTilesCollision() {
        return openWorldTilesCollision;
    }

    public static boolean[] getDungeonTilesCollision() {
        return dungeonTilesCollision;
    }

    public static void setDungeonTilesCollision(boolean[] booleans) {
        dungeonTilesCollision = booleans;
    }

    public static boolean[] getVillageTilesCollision() {
        return villageTilesCollision;
    }

    public static void setVillageTilesCollision(boolean[] villageTilesCollision) {
        TxtStorage.villageTilesCollision = villageTilesCollision;
    }
}
