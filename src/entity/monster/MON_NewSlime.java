package src.entity.monster;

import src.entity.Entity;
import src.entity.object.OBJ_SlimeBall;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.entity.object.OBJ_Rock;
import src.entity.object.OBJ_Shield_Normal;
import src.entity.object.OBJ_Sward_Normal;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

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
        projectile = new OBJ_Rock(gp, 0, 0);

        entityWidth = (4)*16;
        entityHeight = (4)*16;
        solidArea.x = 4;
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

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(DOWN, new BufferedImage[] {
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniDown1", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniDown3", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniDown4", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniDown6", entityWidth, entityHeight)
        });
        animations.put(UP, new BufferedImage[] {
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeUp1", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeUp2", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeUp3", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeUp4", entityWidth, entityHeight)
        });
        animations.put(LEFT, new BufferedImage[] {
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeLeft1", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeLeft3", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeLeft4", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"redSlimeLeft6", entityWidth, entityHeight)
        });
        animations.put(RIGHT, new BufferedImage[] {
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRight1", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRight2", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRight3", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRight4", entityWidth, entityHeight)
        });

        animations.put(IDEAL, new BufferedImage[] {
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRedIdeal1", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRedIdeal2", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRedIdeal3", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Monster.Slime.prePathMiniRed+"miniRedIdeal4", entityWidth, entityHeight)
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

        int i = gp.random.nextInt(100) + 1;
        shootAvailableCounter += 5;
        if(i > 99 && !projectile.alive && shootAvailableCounter >= 30) {
            shootAvailableCounter = 0;
            int WORLD_X = worldX + solidArea.x + (solidArea.width - this.projectile.solidArea.width)/2;
            int WORLD_Y = worldY + solidArea.y + (solidArea.height - this.projectile.solidArea.height)/2;
            projectile.set(WORLD_X, WORLD_Y, direction, true, projectile.maxLife, this, 1, 1);
            // CHECK VACANCY
            gp.getCurrentMapProjectiles().add(projectile);
             gp.playSE(gp.music.tikTik); // SE FIREBALL
        }
    }

    public void damageReaction(int damage) {
        this.life -= damage;
        this.onPath = true;
        this.invincible = true;
        this.hpBarOn = true;
        actionLockCounter = 0;
        direction = gp.player.direction;
    }

    // DROP SYSTEM
    public Entity getDrop(){
        Entity entity;

        int probability = gp.random.nextInt(100)+1;
        if(probability < 50) {
            entity = new OBJ_Shield_Normal(gp, worldX + entityWidth/2, worldY + entityHeight/2);
        }
        else if(probability < 100) {
            entity = new OBJ_Sward_Normal(gp, worldX + entityWidth/2, worldY + entityHeight/2);
        } else {
            entity = new OBJ_SlimeBall(gp,worldX + entityWidth/2, worldY + entityHeight/2);
        }
        entity.alive = true;
        return entity;
    }
}
