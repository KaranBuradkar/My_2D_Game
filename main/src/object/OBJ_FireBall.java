package main.src.object;

import java.awt.Color;

import main.src.entity.Projectile;
import main.src.main.GamePanel;
import main.src.utilz.ResPath;

public class OBJ_FireBall extends Projectile {

    GamePanel gp;

    public OBJ_FireBall(GamePanel gp) {
        super(gp);
        this.gp = gp;

        name = "fireball";
        speed = 5;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        alive = false;
        hasAnimation = true;

        entityWidth = 16*2;
        entityHeight = 32*2;
        getImage();
    }

    private void getImage() {
        up1 = setUp(ResPath.Objects.prePathFireball+"fireballup_f1", entityWidth, entityHeight);
        up2 = setUp(ResPath.Objects.prePathFireball+"fireballup_f2", entityWidth, entityHeight);
        down1 = setUp(ResPath.Objects.prePathFireball+"fireballdown_f1", entityWidth, entityHeight);
        down2 = setUp(ResPath.Objects.prePathFireball+"fireballdown_f2", entityWidth, entityHeight);
        left1 = setUp(ResPath.Objects.prePathFireball+"fireballleft_f1", entityHeight, entityWidth);
        left2 = setUp(ResPath.Objects.prePathFireball+"fireballleft_f2", entityHeight, entityWidth);
        right1 = setUp(ResPath.Objects.prePathFireball+"fireballright_f1", entityHeight, entityWidth);
        right2 = setUp(ResPath.Objects.prePathFireball+"fireballright_f2", entityHeight, entityWidth);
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
        Color color = Color.ORANGE;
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
