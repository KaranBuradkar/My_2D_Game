package src.collision;

import src.entity.Entity;
import src.entity.tiles.interactive.InteractiveTile;
import src.main.GamePanel;
import src.tile.Tile;
import src.utilz.enums.GameMap;

import java.util.List;
import java.util.Map;

public class CollisionChecker {

    private final GamePanel gp;

    // --- Helper variables for checkTile ---
    private int[][] currentMapLayout;
    private Tile[] currentTileDef;
    private int maxCol;
    private int maxRow;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    /**
     * Helper method to check if a specific tile is solid.
     * Handles all boundary and null checks.
     */
    private boolean isSolid(int col, int row) {
        // Boundary checks
        if (col < 0 || col >= maxCol || row < 0 || row >= maxRow) {
            return true; // Treat out-of-bounds as solid
        }

        int tileNum = currentMapLayout[col][row];

        // Tile definition check
        if (tileNum < 0 || tileNum >= currentTileDef.length || currentTileDef[tileNum] == null) {
            return false; // Treat unknown/null tiles as non-solid
        }

        // The actual collision check
        return currentTileDef[tileNum].collision();
    }

    public void checkTile(Entity entity) {

        // --- Setup ---
        // 1. Fix the enum-to-index bug
        int mapIndex = gp.currentMap().ordinal();

        // 2. Get map layout and tile definitions ONCE
        this.currentMapLayout = gp.tileM.getAllMaps().get(gp.currentMap());
        this.currentTileDef = gp.tileM.getTile().get(gp.currentMap());
        this.maxCol = gp.getMaxWorldCol();
        this.maxRow = gp.getMaxWorldRow();

        // --- Entity boundaries ---
        int entityLeftWorldX = entity.getWorldX() + entity.solidArea.x;
        int entityRightWorldX = entity.getWorldX() + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.getWorldY() + entity.solidArea.y;
        int entityBottomWorldY = entity.getWorldY() + entity.solidArea.y + entity.solidArea.height;

        int entityLeftCol = entityLeftWorldX / gp.tileSize;
        int entityRightCol = entityRightWorldX / gp.tileSize;
        int entityTopRow = entityTopWorldY / gp.tileSize;
        int entityBottomRow = entityBottomWorldY / gp.tileSize;

        // --- Predictive Collision Check ---
        switch (entity.direction) {
            case UP:
                entityTopRow = (entityTopWorldY - entity.speed) / gp.tileSize;
                if (isSolid(entityLeftCol, entityTopRow) || isSolid(entityRightCol, entityTopRow)) {
                    entity.collisionOn = true;
                }
                break;
            case DOWN:
                entityBottomRow = (entityBottomWorldY + entity.speed) / gp.tileSize;
                if (isSolid(entityLeftCol, entityBottomRow) || isSolid(entityRightCol, entityBottomRow)) {
                    entity.collisionOn = true;
                }
                break;
            case LEFT:
                entityLeftCol = (entityLeftWorldX - entity.speed) / gp.tileSize;
                if (isSolid(entityLeftCol, entityTopRow) || isSolid(entityLeftCol, entityBottomRow)) {
                    entity.collisionOn = true;
                }
                break;
            case RIGHT:
                entityRightCol = (entityRightWorldX + entity.speed) / gp.tileSize;
                if (isSolid(entityRightCol, entityTopRow) || isSolid(entityRightCol, entityBottomRow)) {
                    entity.collisionOn = true;
                }
                break;

            // --- Diagonals (using your 3-point check logic) ---
            case UP_LEFT:
                entityTopRow = (entityTopWorldY - entity.digonalSpeed) / gp.tileSize;
                entityLeftCol = (entityLeftWorldX - entity.digonalSpeed) / gp.tileSize;
                if (isSolid(entityLeftCol, entityTopRow)  // Top-left corner
                        || isSolid(entityRightCol, entityTopRow) // Top edge
                        || isSolid(entityLeftCol, entityBottomRow)) { // Left edge
                    entity.collisionOn = true;
                }
                break;
            case UP_RIGHT:
                entityTopRow = (entityTopWorldY - entity.digonalSpeed) / gp.tileSize;
                entityRightCol = (entityRightWorldX + entity.digonalSpeed) / gp.tileSize;
                if (isSolid(entityRightCol, entityTopRow) // Top-right corner
                        || isSolid(entityLeftCol, entityTopRow)  // Top edge
                        || isSolid(entityRightCol, entityBottomRow)) { // Right edge
                    entity.collisionOn = true;
                }
                break;
            case DOWN_LEFT:
                entityBottomRow = (entityBottomWorldY + entity.digonalSpeed) / gp.tileSize;
                entityLeftCol = (entityLeftWorldX - entity.digonalSpeed) / gp.tileSize;
                if (isSolid(entityLeftCol, entityBottomRow) // Bottom-left corner
                        || isSolid(entityRightCol, entityBottomRow) // Bottom edge
                        || isSolid(entityLeftCol, entityTopRow)) { // Left edge
                    entity.collisionOn = true;
                }
                break;
            case DOWN_RIGHT:
                entityBottomRow = (entityBottomWorldY + entity.digonalSpeed) / gp.tileSize;
                entityRightCol = (entityRightWorldX + entity.digonalSpeed) / gp.tileSize;
                if (isSolid(entityRightCol, entityBottomRow) // Bottom-right corner
                        || isSolid(entityLeftCol, entityBottomRow)  // Bottom edge
                        || isSolid(entityRightCol, entityTopRow)) { // Right edge
                    entity.collisionOn = true;
                }
                break;
        }
    }

    public int checkInteractiveTile(Entity entity, Map<GameMap, List<InteractiveTile>> allMapTiles) {

        List<InteractiveTile> targetList = allMapTiles.get(gp.currentMap());
        int index = 999;

        entity.solidArea.x = entity.getWorldX() + entity.solidArea.x;
        entity.solidArea.y = entity.getWorldY() + entity.solidArea.y;

        speedUp(entity);

        for(int i = 0; i < targetList.size(); i++) {
            InteractiveTile currentTarget = targetList.get(i);
            if(currentTarget != null) {
                currentTarget.solidArea.x = currentTarget.getWorldX() + currentTarget.solidArea.x;
                currentTarget.solidArea.y = currentTarget.getWorldY() + currentTarget.solidArea.y;

                if(entity.solidArea.intersects(currentTarget.solidArea)) {
                    entity.collisionOn = true;
                    index = i;
                }

                currentTarget.solidArea.x = currentTarget.solidAreaDefaultX;
                currentTarget.solidArea.y = currentTarget.solidAreaDefaultY;
            }
        }
        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;

        return index;
    }

    // OBJECT
    public int checkObject(Entity entity, boolean player) {
        int index = 999;

        // 1. Get the correct list from the map
        List<Entity> currentObjects = gp.obj.get(gp.currentMap());

        // 2. Iterate using the list's .size()
        for(int i = 0; i < currentObjects.size(); i++) {

            // 3. Get the entity from the list using .get(i)
            Entity targetObj = currentObjects.get(i);

            if(targetObj != null) {
                // GET ENTITY'S SOLID AREA POSITION
                entity.solidArea.x = entity.getWorldX() + entity.solidArea.x;
                entity.solidArea.y = entity.getWorldY() + entity.solidArea.y;

                // GET THE OBJECT'S SOLID AREA POSITION
                targetObj.solidArea.x = targetObj.getWorldX() + targetObj.solidArea.x;
                targetObj.solidArea.y = targetObj.getWorldY() + targetObj.solidArea.y;

                speedUp(entity); // This "predicts" the next move

                if(entity.solidArea.intersects(targetObj.solidArea)) {
                    if(targetObj.collision) {
                        entity.collisionOn = true;
                    }
                    if(player) {
                        index = i;
                    }
                }

                // Reset positions
                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                targetObj.solidArea.x = targetObj.solidAreaDefaultX;
                targetObj.solidArea.y = targetObj.solidAreaDefaultY;
            }
        }
        return index;
    }

    // NCP OR MONSTER
    // Note: Your signature uses GameMap, but your GamePanel uses Maps.
// I'll assume they are the same enum.
    public int checkEntity(Entity entity, Map<GameMap, List<Entity>> allMapEntities) {

        // 1. Get the correct list from the map
        List<Entity> targetList = allMapEntities.get(gp.currentMap());
        int index = 999;

        // GET ENTITY'S SOLID AREA POSITION
        entity.solidArea.x = entity.getWorldX() + entity.solidArea.x;
        entity.solidArea.y = entity.getWorldY() + entity.solidArea.y;

        speedUp(entity); // Predict next move

        // 2. Iterate using the list's .size()
        for(int i = 0; i < targetList.size(); i++) {

            // 3. Get the entity from the list using .get(i)
            Entity currentTarget = targetList.get(i);

            if(currentTarget != null) {
                // GET THE TARGET'S SOLID AREA POSITION
                currentTarget.solidArea.x = currentTarget.getWorldX() + currentTarget.solidArea.x;
                currentTarget.solidArea.y = currentTarget.getWorldY() + currentTarget.solidArea.y;

                if(entity.solidArea.intersects(currentTarget.solidArea)) {
                    if(currentTarget != entity) { // Don't collide with self
                        entity.collisionOn = true;
                        index = i;
                    }
                }

                // Reset positions
                currentTarget.solidArea.x = currentTarget.solidAreaDefaultX;
                currentTarget.solidArea.y = currentTarget.solidAreaDefaultY;
            }
        }

        // Reset self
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

            // --- ADD THESE ---
            case UP_LEFT:
                entity.solidArea.y -= entity.digonalSpeed;
                entity.solidArea.x -= entity.digonalSpeed;
                break;
            case UP_RIGHT:
                entity.solidArea.y -= entity.digonalSpeed;
                entity.solidArea.x += entity.digonalSpeed;
                break;
            case DOWN_LEFT:
                entity.solidArea.y += entity.digonalSpeed;
                entity.solidArea.x -= entity.digonalSpeed;
                break;
            case DOWN_RIGHT:
                entity.solidArea.y += entity.digonalSpeed;
                entity.solidArea.x += entity.digonalSpeed;
                break;
        }
    }

    // PLAYER
    public boolean checkPlayer(Entity entity) {

        boolean contactPlayer = false;

        // GET ENTITY'S SOLID AREA POSITION
        entity.solidArea.x = entity.getWorldX() + entity.solidArea.x;
        entity.solidArea.y = entity.getWorldY() + entity.solidArea.y;
        // GET THE OBJECT'S SOLID AREA POSITION
        gp.player.solidArea.x = gp.player.getWorldX() + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.getWorldY() + gp.player.solidArea.y;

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
