package src.world;

import src.main.GamePanel;
import src.resource.paths.MapPath;
import src.storage.TxtStorage;
import src.ui.constants.GameColors;
import src.utilz.FileLoader;
import src.utilz.GameConstant;
import src.utilz.enums.GameMap;

import java.awt.*;
import java.util.EnumMap;
import java.util.Map;

public class WorldMap {

    private final GamePanel gp;
    private final TileManager tileManager;

    private final Map<GameMap, int[][]> allMaps = new EnumMap<>(GameMap.class);

    public WorldMap(GamePanel gp, TileManager tileManager) {
        this.gp = gp;
        this.tileManager = tileManager;

        allMaps.put(GameMap.OPEN_WORLD, TxtStorage.getOpenWorldMap());
        allMaps.put(GameMap.DUNGEON, TxtStorage.getDungeonMap());
        allMaps.put(GameMap.VILLAGE, TxtStorage.getVillageMap());
    }

    public void draw(Graphics2D g2) {
        int tileSize = GameConstant.TILE_SIZE;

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

        TileManager.Tile[] tiles = tileManager.getCurrentTileSheet(currentMap);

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

                TileManager.Tile t = tiles[tileNum];
                if (t == null || t.image() == null) continue;

                // Skip drawing offscreen tiles
                if (screenX + tileSize < 0 || screenX > gp.screenWidth ||
                        screenY + tileSize < 0 || screenY > gp.screenHeight) {
                    continue;
                }

                g2.drawImage(t.image(), screenX, screenY, null);

                if (gp.isDebugOn()) {
                    g2.setColor(GameColors.SOLID_TILE);
                    if (t.collision()) g2.fillRect(screenX, screenY, GameConstant.TILE_SIZE, GameConstant.TILE_SIZE);

                    g2.setColor(Color.BLACK);
                    g2.drawRect(screenX, screenY, GameConstant.TILE_SIZE, GameConstant.TILE_SIZE);
                }
            }
        }
    }

    public int getMaxCol(GameMap map) {
        return allMaps.get(map).length;
    }
    public int getMaxRow(GameMap map) {
        return allMaps.get(map)[0].length;
    }

    public Map<GameMap, int[][]> getAllMaps() {
        return this.allMaps;
    }
    public int[][] getCurrentMap() {
        return this.allMaps.get(gp.currentMap());
    }
}
