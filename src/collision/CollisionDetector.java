package src.collision;

import src.entity.Entity;
import src.main.GamePanel;

public class CollisionDetector {

    private final GamePanel gp;
    public CollisionDetector(GamePanel gp) {
        this.gp = gp;
    }

     // NCP OR MONSTER
     public int[] checkEntity(Entity entity, Entity[][] target) {

        int[] index = new int[4];
        int pointer = 0;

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
                        if(pointer < index.length) {
                            index[pointer] = i;
                            pointer++;
                        }
                    }
                }

                target[gp.getCurrentMapNum()][i].solidArea.x = target[gp.getCurrentMapNum()][i].solidAreaDefaultX;
                target[gp.getCurrentMapNum()][i].solidArea.y = target[gp.getCurrentMapNum()][i].solidAreaDefaultY;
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

    private void speedUp(Entity entity) {
        switch (entity.direction) {
            case UP: entity.solidArea.y -= entity.speed; break;
            case DOWN: entity.solidArea.y += entity.speed; break;
            case LEFT: entity.solidArea.x -= entity.speed; break;
            case RIGHT: entity.solidArea.x += entity.speed; break;
        }
    }
}
