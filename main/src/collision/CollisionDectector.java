package main.src.collision;

import main.src.entity.Entity;
import main.src.main.GamePanel;

public class CollisionDectector<T> {

    private GamePanel gp;
    public CollisionDectector(GamePanel gp) {
        this.gp = gp;
    }

     // NCP OR MONSTER
     public int[] checkEntity(Entity entity, Entity[][] target) {

        int index[] = new int[4];
        int pointer = 0;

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
                        if(pointer < index.length) {
                            index[pointer] = i;
                            pointer++;
                        }
                    }
                }

                target[gp.currentMapNum][i].solidArea.x = target[gp.currentMapNum][i].solidAreaDefaultX;
                target[gp.currentMapNum][i].solidArea.y = target[gp.currentMapNum][i].solidAreaDefaultY;
            }
        }
        entity.solidArea.x = entity.solidAreaDefaultX;
        entity.solidArea.y = entity.solidAreaDefaultY;
        if(pointer > 0)  if(index[0] == 0) 
        {
            return index;
        }
        else return index;
        else return null;
    }
}
