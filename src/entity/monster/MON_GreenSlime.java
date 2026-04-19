package src.entity.monster;

import src.entity.Entity;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.entity.object.OBJ_Coin;
import src.entity.object.OBJ_Rock;
import src.entity.object.OBJ_Shield_Normal;
import src.entity.object.OBJ_Sward_Normal;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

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
        projectile = new OBJ_Rock(gp, 0, 0);

        this.entityWidth = GameConstant.TILE_SIZE;
        this.entityHeight = GameConstant.TILE_SIZE;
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
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                DOWN,
                new BufferedImage[]{
                        uTool.setUp("/res/monster/slime/blueSlime/slimeDown1", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeDown2", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeDown3", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeDown4", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE)
                });
        animations.put(
                UP,
                new BufferedImage[]{
                        uTool.setUp("/res/monster/slime/blueSlime/slimeUp1", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeUp2", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeUp3", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeUp4", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE)
                });

        animations.put(
                LEFT,
                new BufferedImage[]{
                        uTool.setUp("/res/monster/slime/blueSlime/slimeLeft1", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeLeft2", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeLeft3", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeLeft4", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE)
                });

        animations.put(
                RIGHT,
                new BufferedImage[]{
                        uTool.setUp("/res/monster/slime/blueSlime/slimeRight1", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeRight2", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeRight3", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE),
                        uTool.setUp("/res/monster/slime/blueSlime/slimeRight4", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE)
                });
    }

    public void setAction() {
        actionLockCounter++;
        if(actionLockCounter >= 120) {
            actionLockCounter = 0;

            int i = gp.random.nextInt(100) + 1;
            if(i <= 25) {
                direction = UP;
            } else if(i <= 50) {
                direction = DOWN;
            } else if(i <= 75) {
                direction = LEFT;
            } else {
                direction = RIGHT;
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
        if(probability < 50) {
            entity = new OBJ_Coin(gp, 0, 0);
        }
        else if(probability < 80) {
            entity = new OBJ_Coin(gp, 0, 0);
        }
        else if(probability < 100) {
            entity = new OBJ_Shield_Normal(gp);
        }
        else {
            entity = new OBJ_Sward_Normal(gp, 0, 0);
        }
        entity.setWorldX(worldX + this.entityWidth/2 - entity.getEntityWidth()/2);
        entity.setWorldY(worldY + this.entityHeight / 2 - entity.getEntityWidth() / 2);
        entity.alive = true;

        return entity;
    }
}
