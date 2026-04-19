package src.entity.newSystem;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Entity;
import src.entity.object.OBJ_WoodenLog;
import src.main.GamePanel;
import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;

import static src.ui.constants.GameFonts.ARIAL_PLAIN_NORMAL;
import static src.utilz.RespawnConstant.RESPAWN_TREE;

public class IT_DryTree extends InteractiveTile {

    private int respawnCounter = 0;

    // Shared Flyweight model
    private static InteractiveTileModel model;

    // Base prototype instance
    private static IT_DryTree prototype;

    // Initialize prototype and shared model once
    public static void initPrototype(GamePanel gp) {
        if (prototype == null) {
            IT_DryTree tree = new IT_DryTree(gp, 0, 0);
            assert SpriteStorage.TREE != null;
            BufferedImage sprite = SpriteStorage.TREE[0];
            model = new InteractiveTileModel(sprite, Color.BLACK, 6, 1, 20);
            tree.setModel(model);
            prototype = tree;
        }
    }

    public static IT_DryTree cloneFromPrototype(GamePanel gp, int col, int row) {
        if (prototype == null) initPrototype(gp);
        IT_DryTree clone = prototype.cloneEntity(col, row);
        return clone;
    }

    private IT_DryTree(GamePanel gp, int col, int row) {
        super(gp, col, row);

        entityWidth = GameConstant.TILE_SIZE;
        entityHeight = GameConstant.TILE_SIZE;

        animations = new EnumMap<>(EntityDirection.class);
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[0]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});

        solidArea.x = 5 * GameConstant.SCALE;
        solidArea.y = 24 * GameConstant.SCALE;
        solidArea.width = 6 * GameConstant.SCALE;
        solidArea.height = 8 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        destructible = true;
        maxLife = 5;
        life = maxLife;
    }

    @Override
    public void update() {
        super.update();

        if (!destructible) {
            respawnCounter++;
            if (respawnCounter >= RESPAWN_TREE) {
                respawnCounter = 0;
                respawn();
            }
        }
    }

    private void respawn() {
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[0]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});
        life = maxLife;
        destructible = true;
    }

    @Override
    public IT_DryTree cloneEntity(int col, int row) {
        IT_DryTree tree = new IT_DryTree(gp, col, row);
        tree.setModel(model);
        return tree;
    }

    public InteractiveTile getDestroyedForm() {
//        return new IT_Trunk(gp, worldX / GameConstant.TILE_SIZE, worldY / GameConstant.TILE_SIZE);
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[1]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});
        destructible = false;
        life = 0;
        return this;
    }

    @Override
    public Entity getDrop() {
        return new OBJ_WoodenLog(gp, worldX + entityWidth / 2, worldY + entityHeight / 2);
    }

    @Override
    protected void drawDebug(Graphics2D g2, int x, int y) {
        super.drawDebug(g2, x, y);

        g2.setColor(Color.yellow);
        g2.setFont(ARIAL_PLAIN_NORMAL);
        g2.drawString("respawn: " + respawnCounter + " / "+RESPAWN_TREE, x + entityWidth, y + solidArea.y);
        g2.drawString("life: " + life + " / " + maxLife, x + entityWidth, y + GameConstant.TILE_SIZE / 3 + solidArea.y);
    }

    // Particle data (shared via model)
    public Color getParticleColor() {
        return model.particleColor();
    }

    public int getParticleSize() {
        return model.particleSize();
    }

    public int getParticleSpeed() {
        return model.particleSpeed();
    }

    public int getParticleMaxLife() {
        return model.particleMaxLife();
    }
}
