package src.tile;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.EnumMap;
import java.util.Map;

import src.main.GamePanel;
import src.resource.FileLoader;
import src.storage.TilesStorage;
import src.utilz.*;
import src.utilz.enums.GameMap;

public class TileManager {

    private final CustomLogging log = CustomLogging.instance(getClass().getName());

    private final GamePanel gp;
    private final Map<GameMap, Tile[]> tile = new EnumMap<>(GameMap.class);
    private final int[][][] allMaps;

    public String currentMapPath = GameSpritePath.Map.defaultMap;

    public TileManager(GamePanel gp)
    {
        this.gp = gp;

        allMaps = new int[10][gp.getMaxWorldCol()][gp.getMaxWorldRow()];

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

        loadMap(currentMapPath, Constants.WORLD_MAP); // MAP LOCATION AND CURRENT MAP NUM PASSED
        loadMap(GameSpritePath.Map.dungeonMapTxt, Constants.DUNGEON_MAP); // MAP LOCATION AND CURRENT MAP NUM PASSED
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

    public void loadMap(String mapPath, int map) {
        try (InputStream is = getClass().getResourceAsStream(mapPath)) {
            assert is != null;
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

                for (int row = 0; row < gp.maxWorldRow; row++) {
                    String line = br.readLine();
                    if (line == null) {
                        log.warn("Error: Unexpected end of map file at row " + row);
                        break;
                    }

                    String[] numbers = line.trim().split("\\s+"); // handles multiple spaces
                    if (numbers.length < gp.maxWorldCol) {
                        log.warn("Warning: Row " + row + " has fewer columns (" +
                                numbers.length + ") than expected (" + gp.maxWorldCol + ")");
                    }

                    for (int col = 0; col < gp.maxWorldCol && col < numbers.length; col++) {
                        try {
                            int num = Integer.parseInt(numbers[col]);
                            allMaps[map][col][row] = num;
                        } catch (NumberFormatException e) {
                            log.warn("Invalid number at row " + row + ", col " + col + ": " + numbers[col]);
                            allMaps[map][col][row] = 0; // fallback
                        }
                    }
                }

            }
        } catch (IOException e) {
            log.error("reading map file \"" + mapPath+"\" "+e.getMessage());
        }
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
        Tile[] tiles = this.tile.get(currentMap);

        for (int col = worldColStart; col <= worldColEnd; col++) {
            if (col < 0 || col >= allMaps[gp.currentMap().ordinal()].length) continue;

            for (int row = worldRowStart; row <= worldRowEnd; row++) {
                if (row < 0 || row >= allMaps[gp.currentMap().ordinal()][col].length) continue;

                int tileNum = allMaps[gp.currentMap().ordinal()][col][row];
                if (tileNum < 0 || tileNum >= tiles.length) continue;

                Tile t = tiles[tileNum];
                if (t == null || t.image() == null) continue;

                int screenX = col * tileSize - playerWorldX + playerScreenX;
                int screenY = row * tileSize - playerWorldY + playerScreenY;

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

    public int[][][] getAllMaps() {
        return this.allMaps;
    }

    public Map<GameMap, Tile[]> getTile() {
        return this.tile;
    }
}