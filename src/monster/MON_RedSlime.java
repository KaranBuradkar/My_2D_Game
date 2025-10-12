package src.monster;

import java.awt.Color;
import java.awt.image.BufferedImage;

import src.entity.Entity;
import src.main.GamePanel;
import src.object.OBJ_Coin;
import src.object.OBJ_Rock;
import src.object.OBJ_Shield_Normal;
import src.object.OBJ_SlimeBall;
import src.utilz.EntityType;
import src.utilz.ResPath;

import static src.utilz.EntityDirection.*;

public class MON_RedSlime extends Entity {

    public MON_RedSlime(GamePanel gp) {
        super(gp);

        type = EntityType.MONSTER;
        name= "Red Slime";
        hasShadow = true;
        alive = true;
        defaultSpeed = 3;
        speed = defaultSpeed;
        digonalSpeed = (int) Math.abs(speed/Math.sqrt(2));
        maxLife = 10;
        life = maxLife;
        attack = 2;
        knockBackPower = 4;
        defense = 0;
        exp = 4;
        projectile = new OBJ_Rock(gp);

        scaledTimes = 3;
        entityWidth = 16 * scaledTimes;
        entityHeight = 16 * scaledTimes;
        solidArea.x = 3 * scaledTimes;
        solidArea.y = 7 * scaledTimes;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 10 * scaledTimes;
        solidArea.height = 8 * scaledTimes;

        getImages();
        setAction();
    }

    public MON_RedSlime(GamePanel gp, int worldX, int worldY) {
        this(gp);
        this.worldX = worldX;
        this.worldY = worldY;
    }

    private void getImages() {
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

        dyingSprite = new BufferedImage[7];
        for(int i=0; i < dyingSprite.length; i++) {
            dyingSprite[i] = setUp("/res/monster/slime/miniRedSlime/redSlimeDying00" +i, entityWidth, entityHeight);
        }
    }
    public void setAction() {

        if(onPath) {
            int goalCol = (gp.player.worldX+gp.player.solidArea.x)/gp.tileSize;
            int goalRow = (gp.player.worldY+gp.player.solidArea.y)/gp.tileSize;

            searchPath(goalCol, goalRow);
        } 
        else {
            actionLockCounter++;
            if(actionLockCounter >= 120) {
                actionLockCounter = 0;

                int index = 25, i = gp.random.nextInt(index*8) + 1;
                if(i <= 25) {
                    direction = UP;
                } else if(i <= index*2) {
                    direction = DOWN;
                } else if(i <= index*3) {
                    direction = LEFT;
                } else if(i <= index*4) {
                    direction = IDEAL;
                }
                // Digonal Directions
                else if(i <= index*5) {
                    direction = UP_LEFT;
                }
                else if(i <= index*6) {
                    direction = DOWN_LEFT;
                }
                else if(i <= index*7) {
                    direction = UP_RIGHT;
                }
                else {
                    direction = DOWN_RIGHT;
                }
            }
        }
    }

    @Override
    public void reachedToPlayer() {
        if (gp.player.life <= 0) onPath = false;
    }

    public Entity getDrop(){
        Entity entity;

        int probability = gp.random.nextInt(100)+1;
        if(probability < 50) {
            entity = new OBJ_Coin(gp);
        }
        else if(probability < 80) {
            entity = new OBJ_Coin(gp);
        }
        else if(probability < 100) {
            entity = new OBJ_Shield_Normal(gp);
        }
        else {
            entity = new OBJ_SlimeBall(gp);
        }

        entity.worldX = worldX + this.entityWidth/2 - entity.entityWidth/2;
        entity.worldY = worldY + this.entityHeight/2 - entity.entityHeight/2;
        entity.alive = true;

        return entity;
    }
    // PARTICLE ATTRIBUTES
    public Color getParticleColor() {
        Color color = Color.RED;
        return color;
    }
    public int getParticleSize() {
        int size = 10;
        return size;
    }
    public int getParticleSpeed() {
        int speed = 2;
        return speed;
    }
    public int getParticleMaxLife() {
        int maxLife = 10;
        return maxLife;
    }
}
