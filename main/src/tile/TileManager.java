package main.src.tile;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import main.src.main.GamePanel;
import main.src.resource.UtilityTool;

public class TileManager extends Tile {
    GamePanel gp;
    public Tile[][] tile;
    public int mapTileNum[][][];
    boolean drawPath = false;

    ArrayList<String> filenames = new ArrayList<>();
    ArrayList<String> collisionStatus = new ArrayList<>();

    BufferedImage image;
    public final String defaultMap = "/main/res/maps/worldMap000.txt";
    public final String dungenMap = "/main/res/maps/dungenMap03.txt";
    public String currentMap = defaultMap;

    public final String defaultTileData = "/main/res/maps/worldMapData000.txt";
    public final String dungenTileData = "/main/res/maps/dungentileData03.txt";
    public String currentTileData = defaultTileData;


    public TileManager(GamePanel gp)
    {
        this.gp = gp;
        // DEBUG
        if(gp.debug) System.out.println("Start Load : TileManager class");

        tile = new Tile[gp.maxMap][];
        // mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];
        // getTileImage();

        // MAP SETUP
        mapSetUp(0, defaultTileData, "newTiles/");
        mapSetUp(1, dungenTileData,  "dungentTilesets/");

        loadMap(defaultMap, gp.worldMap); // MAP LOCATION AND CURRENT MAP NUM PASSED
        loadMap(dungenMap, gp.dungeonMap); // MAP LOCATION AND CURRENT MAP NUM PASSED
        
        // DEBUG
        if(gp.debug) System.out.println("Start Load : TileManager class");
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
            e.printStackTrace();
        }
        

        // INITALIZE TILE ARRAY BASED ON THE FILENAMES SIZE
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
            String maxTile[] = line.trim().split(" ");

            gp.maxWorldCol = maxTile.length;
            gp.maxWorldRow = maxTile.length;

            mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading map data file: " + currentMap);
            e.printStackTrace();
        }
        finally {
            try {
                if (br != null) br.close();
            } catch (IOException e) {
                e.printStackTrace();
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
            if(collisionStatus.get(i).equals("true")) {
                collision = true;
            }
            else collision = false;

            setup(map, i, location + fileName, collision);
        }
    }
    public void setup(int map, int index, String imagePath, boolean collision) {

        if (map < 0 || map >= tile.length || index < 0 || index >= tile[map].length) {
            System.out.println("Error: Invalid map or index: " + map + ", " + index);
            return;
        }
        else {
            UtilityTool uTool = new UtilityTool();
            try {

                tile[map][index] = new Tile();
                InputStream imageStream = getClass().getResourceAsStream("/main/res/tiles/" + imagePath);
                if (imageStream == null) {
                    System.out.println("Error: Tile image not found: " + imagePath+ " at index : "+index);
                    return;
                }
                tile[map][index].image = ImageIO.read(imageStream);
                // IF IMAGE "NULL" THEN CAN CREATE NullPointerException so that check added
                if (tile[map][index].image != null) {
                    tile[map][index].image = uTool.scaleImage(tile[map][index].image, gp.tileSize, gp.tileSize);
                } else {
                    System.out.println("Error: Failed to load image: " + imagePath);
                }
                
                tile[map][index].collision = collision;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void loadMap(String mapPath, int map) {

        try {
            
            InputStream is = getClass().getResourceAsStream(mapPath);
            if (is == null) {
                System.out.println("Error: Map file not found: " + mapPath);
                return;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int col = 0;
            int row = 0;

            while (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                
                String line = br.readLine();

                while (col < gp.maxWorldCol) {
                    
                    String numbers[] = line.trim().split(" ");

                    int num = Integer.parseInt(numbers[col]);

                    mapTileNum[map][col][row] = num;
                    col++;
                }

                if(col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Error reading map file: " + mapPath);
            e.printStackTrace();
        }
              
    }
    public void draw(Graphics2D g2) {

        int worldCol = 0;
        int worldRow = 0;

        while (worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {

            int tileNum = mapTileNum[gp.currentMapNum][worldCol][worldRow];

            int worldX = worldCol * gp.tileSize;
            int worldY = worldRow * gp.tileSize;
            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX 
            && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX 
            && worldY + gp.tileSize > gp.player.worldY - gp.player.screenY 
            && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
                if (tileNum < 0 || tileNum >= tile[gp.currentMapNum].length || tile[gp.currentMapNum][tileNum] == null) {
                    System.out.println("Error: Tile index out of bounds or null: " + tileNum);
                }
                else if (tile[gp.currentMapNum][tileNum] != null && tile[gp.currentMapNum][tileNum].image != null) {
                    g2.drawImage(tile[gp.currentMapNum][tileNum].image, screenX, screenY, null);
                } else {
                    System.out.println("Error: Tile not found at index: " + tileNum);
                }
                
            }

            worldCol++;
            if(worldCol == gp.maxWorldCol) {
                
                worldCol = 0;
                worldRow++;
            }
        }

        // try {
        //     if(drawPath == true) {
        //         for(int i=0; i < gp.pFinder.pathList.size(); i++) {
        //             int worldX = gp.pFinder.pathList.get(i).col * gp.tileSize;
        //             int worldY = gp.pFinder.pathList.get(i).row * gp.tileSize;
        //             int screenX = worldX - gp.player.worldX + gp.player.screenX;
        //             int screenY = worldY - gp.player.worldY + gp.player.screenY;
        //             g2.setColor(Color.black);
        //             g2.fillRect(screenX, screenY, gp.tileSize, gp.tileSize);
        //         }
        //     }
        // } catch (Exception e) {
        //     System.out.println("Error : path accessing error.");
        // }

    }
}