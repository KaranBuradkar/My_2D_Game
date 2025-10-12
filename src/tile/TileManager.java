package src.tile;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import src.main.GamePanel;
import src.resource.UtilityTool;
import src.utilz.Constants;
import src.utilz.ResPath;

public class TileManager extends Tile {
    GamePanel gp;
    public Tile[][] tile;
    public int[][][] mapTileNum;
    boolean drawPath = false;

    ArrayList<String> filenames = new ArrayList<>();
    ArrayList<String> collisionStatus = new ArrayList<>();

    BufferedImage image;
    public String currentMap = ResPath.Map.defaultMap;

    public final String defaultTileData = ResPath.Map.worldTileDateTxt;
    public final String dungeonTileData = ResPath.Map.dungeonTileDateTxt;
    public String currentTileData = defaultTileData;


    public TileManager(GamePanel gp)
    {
        this.gp = gp;
        // DEBUG
        if(gp.isDebugOn()) System.out.println("Start Load : TileManager class");

        tile = new Tile[gp.getMaxMap()][];
        // mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];
        // getTileImage();

        // MAP SETUP
        mapSetUp(0, defaultTileData, "newTiles/");
        mapSetUp(1, dungeonTileData,  "dungentTilesets/");

        loadMap(currentMap, Constants.WORLD_MAP); // MAP LOCATION AND CURRENT MAP NUM PASSED
        loadMap(ResPath.Map.dungeonMapTxt, Constants.DUNGEON_MAP); // MAP LOCATION AND CURRENT MAP NUM PASSED
        
        // DEBUG
        if(gp.isDebugOn()) System.out.println("Start Load : TileManager class");
    }
    public void mapSetUp(int mapNum, String tileData, String location) {
        
        // READ TILE DATA FILE
        InputStream is = getClass().getResourceAsStream(tileData);
        if(is == null) {
            System.out.println("Error: is is Null");
            return;
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(is));

        // GETTING TILE NAMES AND COLLISION INFO FROM THE FILE
        String line;
        try {
            while ((line = br.readLine()) != null) {
                filenames.add(line);
                collisionStatus.add(br.readLine());
            }

        }  catch (IOException e) {
            System.out.println("Error reading tile data file: " + tileData);
        }
        

        // INITIALIZE TILE ARRAY BASED ON THE FILENAMES SIZE
        tile[mapNum] = new Tile[filenames.size()];
        getTileData(mapNum, location); // MUST PASS THE LOCATION OF TILES

        // GET THE MAX COL OR MAX ROW
        is = getClass().getResourceAsStream(currentMap);
        if(is == null) {
            System.out.println("Error: is is Null");
            return;
        }
        br = new BufferedReader(new InputStreamReader(is));
        try {
            
            line = br.readLine();
            String[] maxTile = line.trim().split(" ");

            gp.setMaxWorldCol(maxTile.length);
            gp.setMaxWorldRow(maxTile.length);

            mapTileNum = new int[gp.getMaxMap()][gp.maxWorldCol][gp.maxWorldRow];

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading map data file: " + currentMap);
            System.out.println(e.getMessage());
        }
        finally {
            try {
                br.close();
            } catch (IOException e) {
                System.err.print(e);
            }
        }
        filenames.clear();
        collisionStatus.clear();
    }
    public void getTileData(int map, String location) {
        for(int i = 0; i < filenames.size(); i++) {
            String fileName;
            boolean collision;

            // GET A FILE NAME 
            fileName = filenames.get(i);

            // GET A COLLISION STATUS
            collision = collisionStatus.get(i).equals("true");

            setup(map, i, location + fileName, collision);
        }
    }

    public void setup(int map, int index, String imagePath, boolean collision) {
        if (map < 0 || map >= tile.length || index < 0 || index >= tile[map].length) {
            System.err.println("Error: Invalid map or index: " + map + ", " + index);
            return;
        }

        try (InputStream imageStream = getClass().getResourceAsStream(ResPath.Map.tilesPrePath + imagePath)) {
            if (imageStream == null) {
                System.err.println("Error: Tile image not found: " + imagePath + " (map " + map + ", index " + index + ")");
                return;
            }

            BufferedImage image = ImageIO.read(imageStream);
            if (image == null) {
                System.err.println("Error: Failed to decode image: " + imagePath + " (map " + map + ", index " + index + ")");
                return;
            }

            UtilityTool uTool = new UtilityTool();

            Tile newTile = new Tile();
            newTile.image = uTool.scaleImage(image, gp.tileSize, gp.tileSize);
            newTile.collision = collision;

            tile[map][index] = newTile;

        } catch (IOException e) {
            System.err.println("Error loading tile image: " + imagePath + " (map " + map + ", index " + index + ")");
            e.printStackTrace();
        }
    }

    public void loadMap(String mapPath, int map) {
        try (InputStream is = getClass().getResourceAsStream(mapPath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            for (int row = 0; row < gp.maxWorldRow; row++) {
                String line = br.readLine();
                if (line == null) {
                    System.err.println("Error: Unexpected end of map file at row " + row);
                    break;
                }

                String[] numbers = line.trim().split("\\s+"); // handles multiple spaces
                if (numbers.length < gp.maxWorldCol) {
                    System.err.println("Warning: Row " + row + " has fewer columns (" +
                                    numbers.length + ") than expected (" + gp.maxWorldCol + ")");
                }

                for (int col = 0; col < gp.maxWorldCol && col < numbers.length; col++) {
                    try {
                        int num = Integer.parseInt(numbers[col]);
                        mapTileNum[map][col][row] = num;
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid number at row " + row + ", col " + col + ": " + numbers[col]);
                        mapTileNum[map][col][row] = 0; // fallback
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading map file: " + mapPath);
            System.out.println(e.getMessage());
        }
    }

    public void draw(Graphics2D g2) {
        int mapNum = gp.getCurrentMapNum();
        int tileSize = gp.tileSize;

        int playerWorldX = gp.player.worldX;
        int playerWorldY = gp.player.worldY;
        int playerScreenX = gp.player.screenX;
        int playerScreenY = gp.player.screenY;

        int worldColStart = playerWorldX / tileSize - gp.maxScreenCols / 2 - 1;
        int worldRowStart = playerWorldY / tileSize - gp.maxScreenRows / 2 - 1;

        int worldColEnd = worldColStart + gp.maxScreenCols + 2;
        int worldRowEnd = worldRowStart + gp.maxScreenRows + 2;

        for (int col = worldColStart; col <= worldColEnd; col++) {
            if (col < 0 || col >= mapTileNum[mapNum].length) continue;

            for (int row = worldRowStart; row <= worldRowEnd; row++) {
                if (row < 0 || row >= mapTileNum[mapNum][col].length) continue;

                int tileNum = mapTileNum[mapNum][col][row];
                if (tileNum < 0 || tileNum >= tile[mapNum].length) continue;

                Tile t = tile[mapNum][tileNum];
                if (t == null || t.image == null) continue;

                int screenX = col * tileSize - playerWorldX + playerScreenX;
                int screenY = row * tileSize - playerWorldY + playerScreenY;

                // Skip drawing offscreen tiles
                if (screenX + tileSize < 0 || screenX > gp.screenWidth ||
                    screenY + tileSize < 0 || screenY > gp.screenHeight) {
                    continue;
                }

                g2.drawImage(t.image, screenX, screenY, null);

                if (gp.isDebugOn()) g2.drawRect(screenX, screenY, gp.tileSize, gp.tileSize);
            }
        }
    }
    
}