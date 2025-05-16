package main.src.monster;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.object.OBJ_Coin;
import main.src.object.OBJ_Rock;
import main.src.object.OBJ_Shield_Normal;
import main.src.object.OBJ_Sward_Normal;
import main.src.utilz.EntityType;

public class MON_GreenSlime extends Entity {


    public MON_GreenSlime(GamePanel gp) {
        super(gp);

        type = EntityType.MONSTER;
        name= "Green Slime";
        hasShadow = true;
        canJump = true;
        alive = true;
        defaultSpeed = 1;
        speed = defaultSpeed;
        maxLife = 4;
        life = maxLife;
        attack = 2;
        knockBackPower = 5;
        defense = 0;
        exp = 2;
        projectile = new OBJ_Rock(gp);

        this.entityWidth = gp.tileSize;
        this.entityHeight = gp.tileSize;
        solidArea.x = 3 * 2;
        solidArea.y = 11*2;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 18*2;
        solidArea.height = 13*2;

        getImages();
        actionLockCounter = 120;
        setAction();
    }

    public void getImages() {

        up1 = setUp("/res/monster/slime/blueSlime/slimeUp1", gp.tileSize, gp.tileSize);
        up2 = setUp("/res/monster/slime/blueSlime/slimeUp2", gp.tileSize, gp.tileSize);
        up3 = setUp("/res/monster/slime/blueSlime/slimeUp3", gp.tileSize, gp.tileSize);
        up4 = setUp("/res/monster/slime/blueSlime/slimeUp4", gp.tileSize, gp.tileSize);
        left1 = setUp("/res/monster/slime/blueSlime/slimeLeft1", gp.tileSize, gp.tileSize);
        left2 = setUp("/res/monster/slime/blueSlime/slimeLeft2", gp.tileSize, gp.tileSize);
        left3 = setUp("/res/monster/slime/blueSlime/slimeLeft3", gp.tileSize, gp.tileSize);
        left4 = setUp("/res/monster/slime/blueSlime/slimeLeft4", gp.tileSize, gp.tileSize);
        right1 = setUp("/res/monster/slime/blueSlime/slimeRight1", gp.tileSize, gp.tileSize);
        right2 = setUp("/res/monster/slime/blueSlime/slimeRight2", gp.tileSize, gp.tileSize);
        right3 = setUp("/res/monster/slime/blueSlime/slimeRight3", gp.tileSize, gp.tileSize);
        right4 = setUp("/res/monster/slime/blueSlime/slimeRight4", gp.tileSize, gp.tileSize);
        down1 = setUp("/res/monster/slime/blueSlime/slimeDown1", gp.tileSize, gp.tileSize);
        down2 = setUp("/res/monster/slime/blueSlime/slimeDown2", gp.tileSize, gp.tileSize);
        down3 = setUp("/res/monster/slime/blueSlime/slimeDown3", gp.tileSize, gp.tileSize);
        down4 = setUp("/res/monster/slime/blueSlime/slimeDown4", gp.tileSize, gp.tileSize);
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

        // int i = gp.random.nextInt(100) + 1;
        // shootAvailableCounter += 5;
        // if(i > 99 && projectile.alive == false && shootAvailableCounter >= 30) {
        //     shootAvailableCounter = 0;
        //     projectile.set(worldX, worldY, direction, true, projectile.maxLife, this);
        //     // gp.projectileList.add(projectile);
        //     // CHECK VACANCY
        //     if(projectile != null) {
        //         for(int j=0; j < gp.projectile[0].length; j++) {
        //             if(gp.projectile[gp.currentMapNum][j] == null) {
        //                 gp.projectile[gp.currentMapNum][j] = projectile;
        //                 break;
        //             }
        //         }
        //     }
        //     // gp.playSE(gp.music.fireball); // SE FIREBALL
        // }
    }

    // public void damageRection() {
    //     actionLockCounter = 0;
    //     direction = gp.player.direction;
    // }
    public Entity getDrop(){
        Entity entity = null;

        int probability = gp.random.nextInt(100)+1;
        if(probability >= 0 && probability < 50) {
            entity = new OBJ_Coin(gp);
        }
        else if(probability >= 50 && probability < 80) {
            entity = new OBJ_Coin(gp);
        }
        else if(probability >= 80 && probability < 100) {
            entity = new OBJ_Shield_Normal(gp);
        }
        else if(probability == 100) {
            entity = new OBJ_Sward_Normal(gp);
        }
        entity.worldX = worldX + this.entityWidth/2 - entity.entityWidth/2;
        entity.worldY = worldY + this.entityHeight/2 - entity.entityHeight/2;
        entity.alive = true;

        return entity;
    }
}
