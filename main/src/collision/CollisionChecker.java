package main.src.collision;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.Constants;

public class CollisionChecker {
    
    GamePanel gp;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    // TILE
    public void checkTile(Entity entity) {
        
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x +entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY = entity.worldY + entity.solidArea.y +entity.solidArea.height;

        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        // EXTRA PROTECTION
        if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE
        if (entityRightCol >= Constants.MAX_WORLD_COL) entityRightCol = Constants.MAX_WORLD_COL - 1; // FOR EXTRA CARE
        if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
        if (entityBottomRow >= Constants.MAX_WORLD_ROW) entityBottomRow = Constants.MAX_WORLD_ROW - 1; // FOR EXTRA CARE


        int tileNum1, tileNum2, tileNum3;

        switch (entity.direction) {
            case "up":
                entityTopRow = (entityTopWorldY - entity.speed) / gp.tileSize;
                if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityTopRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||   tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null) {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true 
                    || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true) entity.collisionOn = true;
                } 
                break;

            case "down":
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (entityBottomRow >= Constants.MAX_WORLD_ROW) entityBottomRow = Constants.MAX_WORLD_ROW - 1; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null) {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true 
                    || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true) entity.collisionOn = true;
                }               
                break;

            case "left":
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null) {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true 
                    || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true) entity.collisionOn = true;
                } 
                break;

            case "right":
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                if (entityRightCol >= Constants.MAX_WORLD_COL) entityRightCol = Constants.MAX_WORLD_COL - 1; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null) {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true 
                    ||  gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true) entity.collisionOn = true;
                }           
                break;
            
            case "topLeft":
                entityTopRow = (entityTopWorldY - entity.digonalSpeed) / gp.tileSize;
                entityLeftCol = (entityLeftWorldX - entity.digonalSpeed) / gp.tileSize;
                if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
                if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityTopRow];
                tileNum3 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum3].collision == true) entity.collisionOn = true;
                } 
                break;

            case "topRight":
                entityTopRow = (entityTopWorldY - entity.digonalSpeed) / gp.tileSize;
                entityRightCol = (entityRightWorldX + entity.digonalSpeed) / gp.tileSize;
                if (entityRightCol >= Constants.MAX_WORLD_COL) entityRightCol = Constants.MAX_WORLD_COL - 1; // FOR EXTRA CARE
                if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityTopRow];
                tileNum3 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityBottomRow];                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum3].collision == true) entity.collisionOn = true;
                } 
                break;
            case "bottomLeft":
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (entityBottomRow >= Constants.MAX_WORLD_ROW) entityBottomRow = Constants.MAX_WORLD_ROW - 1; // FOR EXTRA CARE  
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE

                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityBottomRow]; 
                tileNum3 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityTopRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum3].collision == true) entity.collisionOn = true;
                } 
                break;      
            
            case "bottomRight":
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (entityBottomRow >= Constants.MAX_WORLD_ROW) entityBottomRow = Constants.MAX_WORLD_ROW - 1; // FOR EXTRA CARE  
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                if (entityRightCol >= Constants.MAX_WORLD_COL) entityRightCol = Constants.MAX_WORLD_COL - 1; // FOR EXTRA CARE

                tileNum1 = gp.tileM.mapTileNum[gp.currentMapNum][entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityBottomRow];
                tileNum3 = gp.tileM.mapTileNum[gp.currentMapNum][entityRightCol][entityTopRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.currentMapNum].length && gp.tileM.tile[gp.currentMapNum][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.currentMapNum][tileNum1].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum2].collision == true || gp.tileM.tile[gp.currentMapNum][tileNum3].collision == true) entity.collisionOn = true;
                } 
                break;      
        }
    }

    // OBJECT
    public int checkObject(Entity entity, boolean player) {

        int index = 999;

        for(int i=0; i<gp.obj[0].length; i++) {

            if(gp.obj[gp.currentMapNum][i] != null) {

                // GET ENTITY'S SOLID AREA POSITION
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // GET THE OBJECT'S SOLID AREA POSITION
                gp.obj[gp.currentMapNum][i].solidArea.x = gp.obj[gp.currentMapNum][i].worldX + gp.obj[gp.currentMapNum][i].solidArea.x;
                gp.obj[gp.currentMapNum][i].solidArea.y = gp.obj[gp.currentMapNum][i].worldY + gp.obj[gp.currentMapNum][i].solidArea.y;

                switch (entity.direction) {
                    case "up": entity.solidArea.y -= entity.speed; break;
                    case "down": entity.solidArea.y += entity.speed; break;
                    case "left": entity.solidArea.x -= entity.speed; break;
                    case "right": entity.solidArea.x += entity.speed; break;
                }

                if(entity.solidArea.intersects(gp.obj[gp.currentMapNum][i].solidArea)) {
                    if(gp.obj[gp.currentMapNum][i].collision == true) {
                        entity.collisionOn = true;
                    }
                    if(player == true) {
                        index = i;
                    }
                }

                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                gp.obj[gp.currentMapNum][i].solidArea.x = gp.obj[gp.currentMapNum][i].solidAreaDefaultX;
                gp.obj[gp.currentMapNum][i].solidArea.y = gp.obj[gp.currentMapNum][i].solidAreaDefaultY;

            }
        }
        return index; 
    }

    // NCP OR MONSTER
    public int checkEntity(Entity entity, Entity[][] target) {
        int index = 999;

        // GET ENTITY'S SOLID AREA POSITION
        entity.solidArea.x = entity.worldX + entity.solidArea.x;
        entity.solidArea.y = entity.worldY + entity.solidArea.y;

        switch (entity.direction) {
            case "up": entity.solidArea.y -= entity.speed; break;
            case "down": entity.solidArea.y += entity.speed; break;
            case "left": entity.solidArea.x -= entity.speed; break;
            case "right": entity.solidArea.x += entity.speed; break;
        }

        for(int i = 0; i < target[0].length; i++) {
            if(target[gp.currentMapNum][i] != null) {

                // GET THE OBJECT'S SOLID AREA POSITION
                target[gp.currentMapNum][i].solidArea.x = target[gp.currentMapNum][i].worldX + target[gp.currentMapNum][i].solidArea.x;
                target[gp.currentMapNum][i].solidArea.y = target[gp.currentMapNum][i].worldY + target[gp.currentMapNum][i].solidArea.y;

                if(entity.solidArea.intersects(target[gp.currentMapNum][i].solidArea)) {
                    if(target[gp.currentMapNum][i] != entity) {
                        entity.collisionOn = true;
                        index = i;
                    }
                }

                target[gp.currentMapNum][i].solidArea.x = target[gp.currentMapNum][i].solidAreaDefaultX;
                target[gp.currentMapNum][i].solidArea.y = target[gp.currentMapNum][i].solidAreaDefaultY;
            }
        }
        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;

        return index;
    }

    // PLAYER
    public boolean checkPlayer(Entity entity) {

        boolean contactPlayer = false;

        // GET ENTITY'S SOLID AREA POSITION
        entity.solidArea.x = entity.worldX + entity.solidArea.x;
        entity.solidArea.y = entity.worldY + entity.solidArea.y;
        // GET THE OBJECT'S SOLID AREA POSITION
        gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;

        switch (entity.direction) {
            case "up": entity.solidArea.y -= entity.speed; break;
            case "down": entity.solidArea.y += entity.speed; break;
            case "left": entity.solidArea.x -= entity.speed; break;
            case "right": entity.solidArea.x += entity.speed; break;
        }

        if(entity.solidArea.intersects(gp.player.solidArea)) {
            entity.collisionOn = true;
            contactPlayer = true;
        }

        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;
        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;

        return contactPlayer;
    }
}
