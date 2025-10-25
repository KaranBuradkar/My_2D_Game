package src.entity.object;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Projectile;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.GameSpritePath;

import static src.utilz.enums.EntityDirection.*;
import static src.utilz.enums.EntityDirection.RIGHT;

public class OBJ_FireBall extends Projectile {

    public OBJ_FireBall(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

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
        imageSetUp();
    }

    private void imageSetUp() {

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                UP,
                new BufferedImage[]{
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballup_f1", entityWidth, entityHeight),
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballup_f2", entityWidth, entityHeight)
                });
        animations.put(
                DOWN,
                new BufferedImage[]{
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballdown_f1", entityWidth, entityHeight),
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballdown_f2", entityWidth, entityHeight)
                });

        animations.put(
                LEFT,
                new BufferedImage[]{
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballleft_f1", entityHeight, entityWidth),
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballleft_f2", entityHeight, entityWidth)
                });

        animations.put(
                RIGHT,
                new BufferedImage[]{
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballright_f1", entityHeight, entityWidth),
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"fireballright_f2", entityHeight, entityWidth)
                });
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
