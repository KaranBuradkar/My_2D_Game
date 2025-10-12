package src.monster;

import src.entity.Entity;
import src.main.GamePanel;
import src.object.OBJ_Rock;
import src.object.OBJ_Shield_Normal;
import src.object.OBJ_Sward_Normal;
import src.utilz.EntityType;
import src.utilz.ResPath;

import static src.utilz.EntityDirection.*;

public class MON_NewSlime extends Entity {


    public MON_NewSlime(GamePanel gp) {
        super(gp);

        type = EntityType.MONSTER;
        name= "New Slime";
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

    public MON_NewSlime(GamePanel gp, int col, int row) {
        this(gp);
        this.worldX = col * gp.tileSize;
        this.worldY = row * gp.tileSize;
    }

    public void getImages() {

        down1 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniDown1", entityWidth, entityHeight);
        down2 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniDown3", entityWidth, entityHeight);
        down3 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniDown4", entityWidth, entityHeight);
        down4 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniDown6", entityWidth, entityHeight);

        up1 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeUp1", entityWidth, entityHeight);
        up2 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeUp2", entityWidth, entityHeight);
        up3 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeUp3", entityWidth, entityHeight);
        up4 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeUp4", entityWidth, entityHeight);

        left1 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeLeft1", entityWidth, entityHeight);
        left2 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeLeft3", entityWidth, entityHeight);
        left3 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeLeft4", entityWidth, entityHeight);
        left4 = setUp(ResPath.Monster.Slime.prePathMiniRed+"redSlimeLeft6", entityWidth, entityHeight);

        right1 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRight1", entityWidth, entityHeight);
        right2 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRight2", entityWidth, entityHeight);
        right3 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRight3", entityWidth, entityHeight);
        right4 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRight4", entityWidth, entityHeight);

        ideal1 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRedIdeal1", entityWidth, entityHeight);
        ideal2 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRedIdeal2", entityWidth, entityHeight);
        ideal3 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRedIdeal3", entityWidth, entityHeight);
        ideal4 = setUp(ResPath.Monster.Slime.prePathMiniRed+"miniRedIdeal4", entityWidth, entityHeight);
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

        int i = gp.random.nextInt(100) + 1;
        shootAvailableCounter += 5
        ;
        if(i > 99 && !projectile.alive && shootAvailableCounter >= 30) {
            shootAvailableCounter = 0;
            int WORLD_X = worldX + solidArea.x + (solidArea.width - this.projectile.solidArea.width)/2;
            int WORLD_Y = worldY + solidArea.y + (solidArea.height - this.projectile.solidArea.height)/2;
            projectile.set(WORLD_X, WORLD_Y, direction, true, projectile.maxLife, this, 1, 1);
            // CHECK VACANCY
            if(projectile != null) {
                for(int j=0; j < gp.projectile[0].length; j++) {
                    if(gp.projectile[gp.getCurrentMapNum()][j] == null) {
                        gp.projectile[gp.getCurrentMapNum()][j] = projectile;
                        break;
                    }
                }
            }
            // gp.playSE(gp.music.fireball); // SE FIREBALL
        }
    }

    public void damageReaction() {
        actionLockCounter = 0;
        direction = gp.player.direction;
    }

    @Override
    protected void reachedToPlayer() {
        if (gp.player.life <= 0) onPath = false;
    }

    // DROP SYSTEM
    public Entity getDrop(){
        Entity entity = null;

        int probability = gp.random.nextInt(100)+1;
        if(probability < 50) {
            entity = new OBJ_Shield_Normal(gp);
        }
        else if(probability < 100) {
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
