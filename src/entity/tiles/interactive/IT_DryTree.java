package src.entity.tiles.interactive;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

public class IT_DryTree extends InteractiveTile{

    GamePanel gp;

    public IT_DryTree(GamePanel gp, int col, int row) {
        super(gp, col, row);
        this.gp = gp;

        this.worldX = gp.tileSize * col;
        this.worldY = gp.tileSize * row;
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        BufferedImage down1 = uTool.setUp(GameSpritePath.iTile.prePath + "treeOBJ", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});

        destructible = true;
        life = 5;
    }
    public boolean isCorrectItem(Entity entity) {
        boolean isCorrectItem = false;

        if(entity.currentWeapon.type == EntityType.SWORD) {
            isCorrectItem = true;
        }

        return isCorrectItem;
    }
    public InteractiveTile getDestroyedForm() {
        InteractiveTile tile = new IT_Trunk(gp, worldX/gp.tileSize, worldY/gp.tileSize);
        return tile;
    }
    public void update() {
        if(invincible == true) {
          invincibleCounter++;
          if(invincibleCounter > 10) {
              invincibleCounter = 0;
              invincible = false;
          }
        }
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

}
