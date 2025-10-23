package src.collision;

import src.entity.Entity;
import src.main.GamePanel;

public class CollisionDetector {

    private final GamePanel gp;
    public CollisionDetector(GamePanel gp) {
        this.gp = gp;
    }

     // NCP OR MONSTER
//     public int[] checkEntity(Entity entity, Entity[][] target) {
//
//        int[] index = new int[4];
//        int pointer = 0;
//
//        // GET ENTITY'S SOLID AREA POSITION
//        entity.solidArea.x = entity.getWorldX() + entity.solidArea.x;
//        entity.solidArea.y = entity.getWorldY() + entity.solidArea.y;
//
//        speedUp(entity);
//
//        for(int i = 0; i < target[0].length; i++) {
//            if(target[gp.getCurrentMap()][i] != null) {
//
//                // GET THE OBJECT'S SOLID AREA POSITION
//                target[gp.getCurrentMap()][i].solidArea.x = target[gp.getCurrentMap()][i].worldX + target[gp.getCurrentMap()][i].solidArea.x;
//                target[gp.getCurrentMap()][i].solidArea.y = target[gp.getCurrentMap()][i].worldY + target[gp.getCurrentMap()][i].solidArea.y;
//
//                if(entity.solidArea.intersects(target[gp.getCurrentMap()][i].solidArea)) {
//                    if(target[gp.getCurrentMap()][i] != entity) {
//                        entity.collisionOn = true;
//                        if(pointer < index.length) {
//                            index[pointer] = i;
//                            pointer++;
//                        }
//                    }
//                }
//
//                target[gp.getCurrentMap()][i].solidArea.x = target[gp.getCurrentMap()][i].solidAreaDefaultX;
//                target[gp.getCurrentMap()][i].solidArea.y = target[gp.getCurrentMap()][i].solidAreaDefaultY;
//            }
//        }
//        entity.solidArea.x = entity.solidAreaDefaultX;
//        entity.solidArea.y = entity.solidAreaDefaultY;
//        if(pointer > 0)  if(index[0] == 0)
//        {
//            return index;
//        }
//        else return index;
//        else return null;
//    }

    private void speedUp(Entity entity) {
        switch (entity.direction) {
            case UP: entity.solidArea.y -= entity.speed; break;
            case DOWN: entity.solidArea.y += entity.speed; break;
            case LEFT: entity.solidArea.x -= entity.speed; break;
            case RIGHT: entity.solidArea.x += entity.speed; break;
        }
    }
}
