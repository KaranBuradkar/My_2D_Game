package main.src.object;

import java.awt.Color;

import main.src.entity.Projectile;
import main.src.main.GamePanel;
import main.src.utilz.ResPath;

public class OBJ_Rock extends Projectile {

    GamePanel gp;

    public OBJ_Rock(GamePanel gp) {
        super(gp);
        this.gp = gp;

        name = "Rock";
        speed = 6;
        maxLife = 60;
        life = maxLife;
        attack = 2;
        knockBackPower = 8;
        useCost = 10;
        alive = false;
        hasAnimation = true;

        entityWidth = (8)*2;
        entityHeight = (8)*2;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
        getImage();
    }

    private void getImage() {
        up1 =   setUp(ResPath.Objects.prePathFireball+"rock", entityWidth, entityHeight);
        up2 =   setUp(ResPath.Objects.prePathFireball+"rock2",entityWidth, entityHeight);
        down1 = setUp(ResPath.Objects.prePathFireball+"rock", entityWidth, entityHeight);
        down2 = setUp(ResPath.Objects.prePathFireball+"rock2",entityWidth, entityHeight);
        left1 = setUp(ResPath.Objects.prePathFireball+"rock", entityHeight, entityWidth);
        left2 = setUp(ResPath.Objects.prePathFireball+"rock2",entityHeight, entityWidth);
        right1 =setUp(ResPath.Objects.prePathFireball+"rock", entityHeight, entityWidth);
        right2 =setUp(ResPath.Objects.prePathFireball+"rock2",entityHeight, entityWidth);
    }

    public void showAnimation() {
        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > 6) {
            if(spriteNum == 1){
                spriteNum = 2;
            } else if(spriteNum == 2) {
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    } 
    // PARTICLE ATTRIBUTES
    public Color getParticleColor() {
        Color color = Color.GRAY;
        return color;
    }
    public int getParticleSize() {
        int size = 6;
        return size;
    }
    public int getParticleSpeed() {
        int speed = 1;
        return speed;
    }
    public int getParticleMaxLife() {
        int maxLife = 20;
        return maxLife;
    }
}
