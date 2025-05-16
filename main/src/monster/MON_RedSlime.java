package main.src.monster;

import java.awt.Color;
import java.awt.image.BufferedImage;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.object.OBJ_Coin;
import main.src.object.OBJ_Rock;
import main.src.object.OBJ_Shield_Normal;
import main.src.object.OBJ_SlimeBall;
import main.src.object.OBJ_Sward_Normal;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class MON_RedSlime extends Entity {

    public MON_RedSlime(GamePanel gp) {
        super(gp);

        type = EntityType.MONSTER;
        name= "Red Slime";
        direction = "down";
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
            dyingSprite[i] = setUp("/main/res/monster/slime/miniRedSlime/redSlimeDying00"+i, entityWidth, entityHeight);
        }
    }
    public void setAction() {

        if(onPath == true) {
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
                    direction = "up";
                } else if(i > index && i <= index*2) {
                    direction = "down";
                } else if(i > index*2 && i <= index*3) {
                    direction = "left";
                } else if(i > index*3 && i <= index*3) {
                    direction = "right";
                }
                else if(i > index*3 && i <= index*4) {
                    direction = "ideal";
                }
                // Digonal Directions
                else if(i > index*4 && i <= index*5) {
                    direction = "topLeft";
                }
                else if(i > index*5 && i <= index*6) {
                    direction = "bottomLeft";
                }
                else if(i > index*6 && i <= index*7) {
                    direction = "topRight";
                }
                else if(i > index*7 && i <= index*8) {
                    direction = "bottomRight";
                }
            }
        }
    }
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
        entity = new OBJ_SlimeBall(gp);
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
