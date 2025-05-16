package main.src.monster;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.object.OBJ_Rock;
import main.src.object.OBJ_Shield_Normal;
import main.src.object.OBJ_Sward_Normal;
import main.src.utilz.EntityType;

public class MON_NewSlime extends Entity {


    public MON_NewSlime(GamePanel gp) {
        super(gp);

        type = EntityType.MONSTER;
        name= "New Slime";
        direction = "left";
        hasShadow = true;
        alive = true;
        defaultSpeed = 2;
        speed = defaultSpeed;
        maxLife = 10;
        life = maxLife;
        attack = 2;
        knockBackPower = 4;
        defense = 0;
        exp = 4;
        projectile = new OBJ_Rock(gp);

        entityWidth = (4)*16;
        entityHeight = (4)*16;
        solidArea.x = (1)*4;
        solidArea.y = (7)*4;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = (14)*4;
        solidArea.height = (8)*4;

        getImages();
        setAction();
    }

    public void getImages() {

        up1 = setUp("/res/monster/slime/newSlime/newSlime_f1", entityWidth, entityHeight);
        up2 = setUp("/res/monster/slime/newSlime/newSlime_f2", entityWidth, entityHeight);
        up3 = setUp("/res/monster/slime/newSlime/newSlime_f3", entityWidth, entityHeight);
        up4 = setUp("/res/monster/slime/newSlime/newSlime_f4", entityWidth, entityHeight);
        left1 = setUp("/res/monster/slime/newSlime/newSlime_f1", entityWidth, entityHeight);
        left2 = setUp("/res/monster/slime/newSlime/newSlime_f2", entityWidth, entityHeight);
        left3 = setUp("/res/monster/slime/newSlime/newSlime_f3", entityWidth, entityHeight);
        left4 = setUp("/res/monster/slime/newSlime/newSlime_f4", entityWidth, entityHeight);
        right1 = setUp("/res/monster/slime/newSlime/newSlime_f1", entityWidth, entityHeight);
        right2 = setUp("/res/monster/slime/newSlime/newSlime_f2", entityWidth, entityHeight);
        right3 = setUp("/res/monster/slime/newSlime/newSlime_f3", entityWidth, entityHeight);
        right4 = setUp("/res/monster/slime/newSlime/newSlime_f4", entityWidth, entityHeight);
        down1 = setUp("/res/monster/slime/newSlime/newSlime_f1", entityWidth, entityHeight);
        down2 = setUp("/res/monster/slime/newSlime/newSlime_f2", entityWidth, entityHeight);
        down3 = setUp("/res/monster/slime/newSlime/newSlime_f3", entityWidth, entityHeight);
        down4 = setUp("/res/monster/slime/newSlime/newSlime_f4", entityWidth, entityHeight);
    }

    public void setAction() {
        actionLockCounter++;
        if(actionLockCounter >= 120) {
            actionLockCounter = 0;

            int i = gp.random.nextInt(100) + 1;
            if(i <= 25) {
                direction = "up";
            } else if(i > 25 && i <= 50) {
                direction = "down";
            } else if(i > 50 && i <= 75) {
                direction = "left";
            } else if(i > 75 && i <= 100) {
                direction = "right";
            }
        }

        int i = gp.random.nextInt(100) + 1;
        shootAvailableCounter += 5
        ;
        if(i > 99 && projectile.alive == false && shootAvailableCounter >= 30) {
            shootAvailableCounter = 0;
            int WORLDX = worldX + solidArea.x + (solidArea.width - this.projectile.solidArea.width)/2;
            int WORLDY = worldY + solidArea.y + (solidArea.height - this.projectile.solidArea.height)/2;
            projectile.set(WORLDX, WORLDY, direction, true, projectile.maxLife, this, 1, 1);
            // CHECK VACANCY
            if(projectile != null) {
                for(int j=0; j < gp.projectile[0].length; j++) {
                    if(gp.projectile[gp.currentMapNum][j] == null) {
                        gp.projectile[gp.currentMapNum][j] = projectile;
                        break;
                    }
                }
            }
            // gp.playSE(gp.music.fireball); // SE FIREBALL
        }
    }

    public void damageRection() {
        actionLockCounter = 0;
        direction = gp.player.direction;
    }

    // DROP SYSTEM
    public Entity getDrop(){
        Entity entity = null;

        int probability = gp.random.nextInt(100)+1;
        if(probability >= 0 && probability < 50) {
            entity = new OBJ_Shield_Normal(gp);
        }
        else if(probability >= 50 && probability < 100) {
            entity = new OBJ_Sward_Normal(gp);
        }

        if(entity != null) {
            entity.worldX = worldX;
            entity.worldY = worldY;
            entity.alive = true;
        }

        return entity;
    }
}
