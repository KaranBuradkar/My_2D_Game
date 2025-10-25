package src.tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.Map;

import src.main.GamePanel;
import src.resource.FileLoader;
import src.resource.paths.GameFilePath;
import src.resource.paths.GameSpritePath;
import src.storage.TilesStorage;
import src.utilz.*;
import src.utilz.enums.GameMap;

public class TileManager {

    private final CustomLogging log = CustomLogging.instance(getClass().getName());

    private final GamePanel gp;
    private final Map<GameMap, Tile[]> tile = new EnumMap<>(GameMap.class);
    private final Map<GameMap, int[][]> allMaps = new EnumMap<>(GameMap.class);

    public TileManager(GamePanel gp) {
        this.gp = gp;

        // MAP SETUP
        initializeMaps();

        allMaps.put(GameMap.OPEN_WORLD, FileLoader.instance().readMapFile(GameFilePath.Map.worldMapTxt));
        allMaps.put(GameMap.DUNGEON, FileLoader.instance().readMapFile(GameFilePath.Map.dungeonMapTxt));
        allMaps.put(GameMap.VILLAGE, FileLoader.instance().readMapFile(GameFilePath.Map.villageMapTxt));
    }

    private void initializeMaps() {
        // MAP SETUP
        initialiseTiles(
                GameMap.OPEN_WORLD,
                TilesStorage.WORLD_SHEET,
                FileLoader.instance()
                        .readCollisionFile(
                                GameFilePath.Map.open_world_tiles_collision,
                                70
                        )
        );

        initialiseTiles(
                GameMap.DUNGEON,
                TilesStorage.DUNGEON_SHEET,
                FileLoader.instance()
                        .readCollisionFile(
                                GameFilePath.Map.dungeon_tiles_collision,
                                70
                        )
        );

        initialiseTiles(
                GameMap.VILLAGE,
                TilesStorage.VILLAGE_SHEET,
                FileLoader.instance()
                        .readCollisionFile(
                                GameFilePath.Map.village_tiles_collision,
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

    public void draw(Graphics2D g2) {
        int tileSize = gp.tileSize;

        int playerWorldX = gp.player.getWorldX();
        int playerWorldY = gp.player.getWorldY();
        int playerScreenX = gp.player.screenX;
        int playerScreenY = gp.player.screenY;

        int worldColStart = playerWorldX / tileSize - gp.maxScreenCols / 2 - 1;
        int worldRowStart = playerWorldY / tileSize - gp.maxScreenRows / 2 - 1;

        int worldColEnd = worldColStart + gp.maxScreenCols + 2;
        int worldRowEnd = worldRowStart + gp.maxScreenRows + 2;

        GameMap currentMap = gp.currentMap();

        int[][] map = allMaps.get(currentMap);

        Tile[] tiles = this.tile.get(currentMap);

        for (int col = worldColStart; col <= worldColEnd; col++) {

            for (int row = worldRowStart; row <= worldRowEnd; row++) {

                int screenX = col * tileSize - playerWorldX + playerScreenX;
                int screenY = row * tileSize - playerWorldY + playerScreenY;

                if (col < 0 || col >= map.length || row < 0 || row >= map[col].length) {
                    g2.drawImage(tiles[0].image(), screenX, screenY, null);
                    continue;
                }

                int tileNum = map[col][row];
                if (tileNum < 0 || tileNum >= tiles.length) continue;

                Tile t = tiles[tileNum];
                if (t == null || t.image() == null) continue;

                // Skip drawing offscreen tiles
                if (screenX + tileSize < 0 || screenX > gp.screenWidth ||
                    screenY + tileSize < 0 || screenY > gp.screenHeight) {
                    continue;
                }

                g2.drawImage(t.image(), screenX, screenY, null);

                if (gp.isDebugOn()) {
                    g2.setColor(GameColors.SOLID_TILE);
                    if (t.collision()) g2.fillRect(screenX, screenY, gp.tileSize, gp.tileSize);

                    g2.setColor(Color.BLACK);
                    g2.drawRect(screenX, screenY, gp.tileSize, gp.tileSize);
                }
            }
        }
    }

    public Map<GameMap, int[][]> getAllMaps() {
        return this.allMaps;
    }
    public int[][] getCurrentMap() {
        return this.allMaps.get(gp.currentMap());
    }
    public Map<GameMap, Tile[]> getTile() {
        return this.tile;
    }
}