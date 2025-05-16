package main.src.object;

import java.awt.Color;

import main.src.entity.Projectile;
import main.src.main.GamePanel;
import main.src.utilz.ResPath;

public class OBJ_Blade extends Projectile {

    public OBJ_Blade(GamePanel gp) {
        super(gp);

        name = "blade";
        speed = 10;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        this.knockBackPower = 4;
        alive = false;
        hasAnimation = true;
        direction = "down";

        scaledTimes = 3;
        this.entityWidth = 8 * scaledTimes;
        this.entityHeight = 8 *scaledTimes;
        

        // SOLID AREA
        this.solidArea.x = 1;
        this.solidArea.y = 1;
        this.solidAreaDefaultX = solidArea.x;
        this.solidAreaDefaultY = solidArea.y;
        this.solidArea.width = entityWidth;
        this.solidArea.height = entityHeight;

        getImage();
    }
    private void getImage() {
        down1 = setUp(ResPath.Objects.prePathBlade+"down1", entityWidth, entityHeight);
        down2 = setUp(ResPath.Objects.prePathBlade+"down2", entityWidth, entityHeight);
        down3 = setUp(ResPath.Objects.prePathBlade+"down3", entityWidth, entityHeight);
        down4 = setUp(ResPath.Objects.prePathBlade+"down4", entityWidth, entityHeight);

        up1 = down1;
        up2 = down2;
        up3 = down3;
        up4 = down4;

        left1 = down1;
        left2 = down2;
        left3 = down3;
        left4 = down4;

        right1 = down1;
        right2 = down2;
        right3 = down3;
        right4 = down4;
        
    }
    public void showAnimation() {
        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > 6) {
            if(spriteNum == 1) {
                spriteNum = 2;
            } else if(spriteNum == 2) {
                spriteNum = 3;
            } else if(spriteNum == 3) {
                spriteNum = 4;
            } else if(spriteNum == 4) {
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }

    // PARTICLE ATTRIBUTES
    public Color getParticleColor() {
        Color color = Color.WHITE;
        return color;
    }
    public int getParticleSize() {
        int size = 3;
        return size;
    }
    public int getParticleSpeed() {
        int speed = 2;
        return speed;
    }
    public int getParticleMaxLife() {
        int maxLife = 20;
        return maxLife;
    }

}
