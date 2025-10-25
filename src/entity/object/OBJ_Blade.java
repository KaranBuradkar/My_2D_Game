package src.entity.object;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Projectile;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.GameSpritePath;

public class OBJ_Blade extends Projectile {

    public OBJ_Blade(GamePanel gp) { this(gp, 0, 0); }
    public OBJ_Blade(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        name = "blade";
        speed = 14;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        this.knockBackPower = 4;
        userKnockBackPower = 1;
        alive = false;
        hasAnimation = true;

        scaledSize = 3;
        this.entityWidth = 8 * scaledSize;
        this.entityHeight = 8 * scaledSize;
        

        // SOLID AREA
        this.solidArea.x = 1;
        this.solidArea.y = 1;
        this.solidAreaDefaultX = solidArea.x;
        this.solidAreaDefaultY = solidArea.y;
        this.solidArea.width = entityWidth;
        this.solidArea.height = entityHeight;

        imageSetUp();
    }
    private void imageSetUp() {
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[] {
                uTool.setUp(GameSpritePath.Objects.prePathBlade+"down1", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Objects.prePathBlade+"down2", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Objects.prePathBlade+"down3", entityWidth, entityHeight),
                uTool.setUp(GameSpritePath.Objects.prePathBlade+"down4", entityWidth, entityHeight)
        });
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
