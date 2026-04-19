package src.entity.tiles.interactive;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Entity;
import src.entity.object.OBJ_WoodenLog;
import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;

public class IT_DryTree extends InteractiveTile {

    private int destructedCounter = 0;

    public IT_DryTree(GamePanel gp, int col, int row) {
        super(gp, col, row);

        this.worldX = GameConstant.TILE_SIZE * col;
        this.worldY = GameConstant.TILE_SIZE * row;
        entityWidth = GameConstant.TILE_SIZE;
        entityHeight = GameConstant.TILE_SIZE;

        animations = new EnumMap<>(EntityDirection.class);
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[0]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});

        solidArea.x = 5 * GameConstant.SCALE;
        solidArea.y = 20 * GameConstant.SCALE;
        solidArea.width = 6 * GameConstant.SCALE;
        solidArea.height = 12 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        destructible = true;
        maxLife = 5;
        life = maxLife;
    }

    public boolean isCorrectItem(Entity entity) {
        boolean isCorrectItem = false;

        if(entity.currentWeapon.type == EntityType.SWORD) {
            isCorrectItem = true;
        }

        return isCorrectItem;
    }

    @Override
    public void update() {
        super.update();

    }

    public InteractiveTile getDestroyedForm() {
//        InteractiveTile world = new IT_Trunk(gp, worldX/GameConstant.TILE_SIZE, worldY/GameConstant.TILE_SIZE);
//        return world;
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[1]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});
        destructible = false;
        return this;
    }

    private void respawn() {
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[0]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});
        life = maxLife;
        destructible = true;
    }

    // PARTICLE ATTRIBUTES
    public Color getParticleColor() {
        Color color = Color.BLACK;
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

    @Override
    protected void drawDebug(Graphics2D g2, int x, int y) {
        super.drawDebug(g2, x, y);
        g2.setColor(Color.orange);
        g2.drawString("respawnCounter: "+destructedCounter+" / 200", x + entityWidth, y);
    }

    @Override
    public Entity getDrop() {
        return new OBJ_WoodenLog(gp, worldX + entityWidth/2, worldY + entityHeight/2);
    }
}
