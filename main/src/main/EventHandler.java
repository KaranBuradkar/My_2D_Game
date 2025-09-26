package main.src.main;

import main.src.utilz.Constants;

public class EventHandler {
    GamePanel gp;
    EventRect eventRect[][][];

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        // DEBUG
        if(gp.debug) System.out.println("Start Load : EventHandler class");
        this.gp = gp;

        eventRect = new EventRect[gp.maxMap][Constants.MAX_WORLD_COL][Constants.MAX_WORLD_ROW];

        int map = 0;
        int col = 0;
        int row = 0;
        while (map < gp.maxMap && col < Constants.MAX_WORLD_COL && row < Constants.MAX_WORLD_ROW) {
        
            eventRect[map][col][row] = new EventRect();
            eventRect[map][col][row].x = 23;
            eventRect[map][col][row].y = 23;
            eventRect[map][col][row].width = 2;
            eventRect[map][col][row].height = 2;
            eventRect[map][col][row].eventRectDefaultX = eventRect[map][col][row].x;
            eventRect[map][col][row].eventRectDefaultY = eventRect[map][col][row].y;

            col++;
            if(col == Constants.MAX_WORLD_COL) {
                col = 0;
                row++;

                if(row == Constants.MAX_WORLD_ROW) {
                    row = 0;
                    map++;
                }
            }
        }

        // DEBUG
        if(gp.debug) System.out.println("End Load : EventHandler class");
    }

    public void checkEvent() {

        // CHECK IF YHE PLAYER CHARACTER IS MORE THAN 1 TILE AWAY FROM THE LAST EVENT
        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance  = Math.max(xDistance, yDistance);
        if(distance > gp.tileSize) {
            canTouchEvent = true;
        }
        if(canTouchEvent == true) {
            if(hit(0, 26, 23, "up") == true) { damagePit(Constants.dialogueState); }
            else if(hit(Constants.WORLD_MAP, 27, 23, "up") == true) { damagePit(Constants.dialogueState); }
            else if(hit(Constants.WORLD_MAP, 41, 33, "up") == true) { heatlingPool(Constants.dialogueState); }
            else if(hit(0, 23, 27, "up") == true) { teleport(1, 23, 41); }
            else if(hit(1, 23, 42, "down") == true) { teleport(0, 20, 28); }
            else if(hit(0, 24, 55, "any") == true) { teleport(1, 43, 16); }
            else if(hit(1, 43, 16, "down") == true) { teleport(0, 24, 54); }
        }
    }
    public boolean hit(int map, int col, int row, String reqDirection) {
        boolean hit = false;

        if(gp.currentMapNum == map) {

            // ERROR AND EXCEPTION HANDLING
            if(col >= eventRect[0].length || row >= eventRect[0][0].length || eventRect[map][col][row] == null) {
                System.out.println("Error: Index out of bounds for eventRect at col : " + row +" and row : "+row);
                return false;
            }

            gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
            gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
            eventRect[map][col][row].x = col * gp.tileSize + eventRect[map][col][row].x;
            eventRect[map][col][row].y = row * gp.tileSize + eventRect[map][col][row].y;

            if(gp.player.solidArea.intersects(eventRect[map][col][row])) {
                if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
                    hit = true;

                    previousEventX = gp.player.worldX;
                    previousEventY = gp.player.worldY;
                }
            }

            gp.player.solidArea.x = gp.player.solidAreaDefaultX;
            gp.player.solidArea.y = gp.player.solidAreaDefaultY;
            eventRect[map][col][row].x = eventRect[map][col][row].eventRectDefaultX;
            eventRect[map][col][row].y = eventRect[map][col][row].eventRectDefaultY;
        }

        return hit;
    }
    public void damagePit(int gameState) {
        gp.gameState = gameState;
        gp.ui.currentDialogue = "You fall into a pit";
        gp.player.life -= 1;

        if(gp.player.life <= 0) {
            gp.player.life = 0;
        }

        canTouchEvent = false;

    }
    public void heatlingPool(int gameState) {
        if(gp.keyH.enterPressed == true) {
            gp.gameState = gameState;
            gp.ui.currentDialogue = "You drink the water.\nYour life has been recovered.";
            gp.player.life = gp.player.maxLife;
        }
    }
    public void teleport(int map, int col, int row) {
        
        gp.currentMapNum = map;
        gp.player.worldX = gp.tileSize * col;
        gp.player.worldY = gp.tileSize * row;
        previousEventX = gp.player.worldX;
        previousEventY = gp.player.worldY;
        canTouchEvent = false;
    }
}
