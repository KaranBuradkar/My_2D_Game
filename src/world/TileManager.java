package src.tile;

import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.Map;

import src.utilz.FileLoader;
import src.resource.paths.MapPath;
import src.storage.TilesStorage;
import src.utilz.CustomLogging;
import src.utilz.enums.GameMap;

public class TileManager {

    private final CustomLogging log = CustomLogging.instance(getClass().getName());

    private final Map<GameMap, Tile[]> tile = new EnumMap<>(GameMap.class);

    public TileManager() {
        // Tile Sheets setup
        initializeTileSheets();
    }

    private void initializeTileSheets() {
        // MAP SETUP
        initialiseTiles(
                GameMap.OPEN_WORLD,
                TilesStorage.WORLD_SHEET,
                FileLoader.instance()
                        .readCollisionFile(
                                MapPath.open_world_tiles_collision,
                                70
                        )
        );

        initialiseTiles(
                GameMap.DUNGEON,
                TilesStorage.DUNGEON_SHEET,
                FileLoader.instance()
                        .readCollisionFile(
                                MapPath.dungeon_tiles_collision,
                                70
                        )
        );

        initialiseTiles(
                GameMap.VILLAGE,
                TilesStorage.VILLAGE_SHEET,
                FileLoader.instance()
                        .readCollisionFile(
                                MapPath.village_tiles_collision,
                                194
                        )
        );
    }

    private void initialiseTiles(GameMap map, BufferedImage[] worldTiles, boolean[] collision) {

        if (worldTiles == null || collision == null) {
            log.error("Resource is not loaded error");
            return;
        }

        Tile[] currentMap = new Tile[worldTiles.length];
        for (int i=0; i < currentMap.length; i++) {
            if (i < collision.length) {
                currentMap[i] = new Tile(worldTiles[i], collision[i]);
            }
        }
        this.tile.put(map, currentMap);
    }

    public Map<GameMap, Tile[]> getTile() {
        return this.tile;
    }

    public Tile[] getCurrentTileSheet(GameMap gameMap) {
        return this.tile.get(gameMap);
    }

    public record Tile(BufferedImage image, boolean collision) {
        public String toString() {
            return "collision: "+collision;
        }
    }
}