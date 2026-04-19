package src.entity.object;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Projectile;
import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;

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
        animationSpeed = 2;

        this.entityWidth = 9 * GameConstant.SCALE;
        this.entityHeight = 9 * GameConstant.SCALE;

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
        BufferedImage[] sprites = SpriteStorage.BLADE_THREW;

        assert sprites != null;
        animations.put(EntityDirection.DOWN, new BufferedImage[] {
                sprites[0],
                sprites[1],
                sprites[2],
                sprites[3]
        });
    }

    @Override
    protected BufferedImage spriteSelection() {
        BufferedImage image = animations.get(EntityDirection.DOWN)[spriteNum - 1];
        if (image != null) {
            return image;
        }
        return super.spriteSelection();
    }

    // PARTICLE ATTRIBUTES
    public Color getParticleColor() {
        return Color.WHITE;
    }
    public int getParticleSize() {
        return 3;
    }
    public int getParticleSpeed() {
        return 2;
    }
    public int getParticleMaxLife() {
        return 20;
    }

}
