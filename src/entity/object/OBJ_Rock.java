package src.entity.object;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Projectile;
import src.resource.paths.SpritePath;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;

import static src.utilz.enums.EntityDirection.DOWN;

public class OBJ_Rock extends Projectile {

    public OBJ_Rock(GamePanel gp) { this(gp, 0, 0); }
    public OBJ_Rock(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        name = "Rock";
        speed = 10;
        maxLife = 50;
        life = maxLife;
        attack = 2;
        knockBackPower = 8;
        userKnockBackPower = 2;
        useCost = 10;
        alive = false;

        entityWidth = (8)*2;
        entityHeight = (8)*2;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
        imageSetUp();
    }

    private void imageSetUp() {
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                DOWN,
                new BufferedImage[]{
                        uTool.setUp(SpritePath.Objects.prePathFireball+"rock", entityWidth, entityHeight),
                        uTool.setUp(SpritePath.Objects.prePathFireball+"rock2",entityWidth, entityHeight)                       ,
                });
    }

    // PARTICLE ATTRIBUTES
    public Color getParticleColor() {
        return Color.GRAY;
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
