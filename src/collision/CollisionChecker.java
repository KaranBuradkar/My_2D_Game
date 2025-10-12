package src.collision;

import src.entity.Entity;
import src.main.GamePanel;

public class CollisionChecker {
    
    private final GamePanel gp;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    // TILE
    public void checkTile(Entity entity) {
        
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY = entity.worldY + entity.solidArea.y +entity.solidArea.height;

        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        // EXTRA PROTECTION
        if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE
        if (entityRightCol >= gp.getMaxWorldCol()) entityRightCol = gp.getMaxWorldCol() - 1; // FOR EXTRA CARE
        if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
        if (entityBottomRow >= gp.getMaxWorldRow()) entityBottomRow = gp.getMaxWorldRow() - 1; // FOR EXTRA CARE


        int tileNum1, tileNum2, tileNum3;

        switch (entity.direction) {
            case UP:
                entityTopRow = (entityTopWorldY - entity.speed) / gp.tileSize;
                if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityTopRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||   tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null) {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision
                    || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision) entity.collisionOn = true;
                } 
                break;

            case DOWN:
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (entityBottomRow >= gp.getMaxWorldRow()) entityBottomRow = gp.getMaxWorldRow() - 1; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null) {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision
                    || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision) entity.collisionOn = true;
                }               
                break;

            case LEFT:
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null) {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision
                    || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision) entity.collisionOn = true;
                } 
                break;

            case RIGHT:
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                if (entityRightCol >= gp.getMaxWorldCol()) entityRightCol = gp.getMaxWorldCol() - 1; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityBottomRow];
                if (
                        tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length
                        && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                        ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length
                        && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null) {
                    if (
                            gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision
                            || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision
                    ) {
                        entity.collisionOn = true;
                    }
                }           
                break;
            
            case UP_LEFT:
                entityTopRow = (entityTopWorldY - entity.digonalSpeed) / gp.tileSize;
                entityLeftCol = (entityLeftWorldX - entity.digonalSpeed) / gp.tileSize;
                if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
                if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityTopRow];
                tileNum3 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum3].collision) entity.collisionOn = true;
                } 
                break;

            case UP_RIGHT:
                entityTopRow = (entityTopWorldY - entity.digonalSpeed) / gp.tileSize;
                entityRightCol = (entityRightWorldX + entity.digonalSpeed) / gp.tileSize;
                if (entityRightCol >= gp.getMaxWorldCol()) entityRightCol = gp.getMaxWorldCol() - 1; // FOR EXTRA CARE
                if (entityTopRow < 0) entityTopRow = 0; // FOR EXTRA CARE
                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityTopRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityTopRow];
                tileNum3 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityBottomRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum3].collision) entity.collisionOn = true;
                } 
                break;
            case DOWN_LEFT:
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (entityBottomRow >= gp.getMaxWorldRow()) entityBottomRow = gp.getMaxWorldRow() - 1; // FOR EXTRA CARE
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                if (entityLeftCol < 0) entityLeftCol = 0; // FOR EXTRA CARE

                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityBottomRow]; 
                tileNum3 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityTopRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum3].collision) entity.collisionOn = true;
                } 
                break;      
            
            case DOWN_RIGHT:
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (entityBottomRow >= gp.getMaxWorldRow()) entityBottomRow = gp.getMaxWorldRow() - 1; // FOR EXTRA CARE
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                if (entityRightCol >= gp.getMaxWorldCol()) entityRightCol = gp.getMaxWorldCol() - 1; // FOR EXTRA CARE

                tileNum1 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityLeftCol][entityBottomRow];
                tileNum2 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityBottomRow];
                tileNum3 = gp.tileM.mapTileNum[gp.getCurrentMapNum()][entityRightCol][entityTopRow];
                if (tileNum1 >= 0 && tileNum1 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum1] != null
                ||  tileNum2 >= 0 && tileNum2 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum2] != null
                ||  tileNum3 >= 0 && tileNum3 < gp.tileM.tile[gp.getCurrentMapNum()].length && gp.tileM.tile[gp.getCurrentMapNum()][tileNum3] != null) 
                {
                    if (gp.tileM.tile[gp.getCurrentMapNum()][tileNum1].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum2].collision || gp.tileM.tile[gp.getCurrentMapNum()][tileNum3].collision) entity.collisionOn = true;
                } 
                break;      
        }
    }

    // OBJECT
    public int checkObject(Entity entity, boolean player) {

        int index = 999;

        for(int i=0; i<gp.obj[0].length; i++) {

            if(gp.obj[gp.getCurrentMapNum()][i] != null) {

                // GET ENTITY'S SOLID AREA POSITION
                entity.solidArea.x = entity.worldX + entity.solidArea.x;
                entity.solidArea.y = entity.worldY + entity.solidArea.y;

                // GET THE OBJECT'S SOLID AREA POSITION
                gp.obj[gp.getCurrentMapNum()][i].solidArea.x = gp.obj[gp.getCurrentMapNum()][i].worldX + gp.obj[gp.getCurrentMapNum()][i].solidArea.x;
                gp.obj[gp.getCurrentMapNum()][i].solidArea.y = gp.obj[gp.getCurrentMapNum()][i].worldY + gp.obj[gp.getCurrentMapNum()][i].solidArea.y;

                speedUp(entity);

                if(entity.solidArea.intersects(gp.obj[gp.getCurrentMapNum()][i].solidArea)) {
                    if(gp.obj[gp.getCurrentMapNum()][i].collision) {
                        entity.collisionOn = true;
                    }
                    if(player) {
                        index = i;
                    }
                }

                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                gp.obj[gp.getCurrentMapNum()][i].solidArea.x = gp.obj[gp.getCurrentMapNum()][i].solidAreaDefaultX;
                gp.obj[gp.getCurrentMapNum()][i].solidArea.y = gp.obj[gp.getCurrentMapNum()][i].solidAreaDefaultY;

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

        speedUp(entity);

        for(int i = 0; i < target[0].length; i++) {
            if(target[gp.getCurrentMapNum()][i] != null) {

                // GET THE OBJECT'S SOLID AREA POSITION
                target[gp.getCurrentMapNum()][i].solidArea.x = target[gp.getCurrentMapNum()][i].worldX + target[gp.getCurrentMapNum()][i].solidArea.x;
                target[gp.getCurrentMapNum()][i].solidArea.y = target[gp.getCurrentMapNum()][i].worldY + target[gp.getCurrentMapNum()][i].solidArea.y;

                if(entity.solidArea.intersects(target[gp.getCurrentMapNum()][i].solidArea)) {
                    if(target[gp.getCurrentMapNum()][i] != entity) {
                        entity.collisionOn = true;
                        index = i;
                    }
                }

                target[gp.getCurrentMapNum()][i].solidArea.x = target[gp.getCurrentMapNum()][i].solidAreaDefaultX;
                target[gp.getCurrentMapNum()][i].solidArea.y = target[gp.getCurrentMapNum()][i].solidAreaDefaultY;
            }
        }
        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;

        return index;
    }

    private void speedUp(Entity entity) {
        switch (entity.direction) {
            case UP: entity.solidArea.y -= entity.speed; break;
            case DOWN: entity.solidArea.y += entity.speed; break;
            case LEFT: entity.solidArea.x -= entity.speed; break;
            case RIGHT: entity.solidArea.x += entity.speed; break;
        }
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

        speedUp(entity);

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
