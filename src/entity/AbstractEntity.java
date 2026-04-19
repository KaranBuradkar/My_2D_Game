package src.entity;

import src.utilz.CustomLogging;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Map;

import static src.utilz.GameConstant.TILE_SIZE;
import static src.utilz.enums.EntityDirection.UP;
import static src.utilz.enums.EntityDirection.DOWN;
import static src.utilz.enums.EntityDirection.RIGHT;
import static src.utilz.enums.EntityDirection.LEFT;

public abstract class AbstractEntity {

    protected final CustomLogging log;

    protected final GamePanel gp;
    protected int worldX = 0, worldY = 0;
    protected int entityWidth = 48;
    protected int entityHeight = 48;

    // SOLID AREA
    public int solidAreaDefaultX, solidAreaDefaultY;
    public final Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public final Rectangle attackArea = new Rectangle(0, 0, 0, 0);

    protected AbstractEntity(GamePanel gp) {
        this.gp = gp;
        log = CustomLogging.instance(this.getClass().getName());
    }

    protected final EntityDirection oppositeDirection(EntityDirection direction) {
        return switch (direction) {
            case DOWN -> UP;
            case LEFT -> RIGHT;
            case UP -> DOWN;
            case RIGHT -> LEFT;
            default -> direction;
        };
    }

    protected final void setAlphaValue(Graphics2D g2, float alphaValue) {
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
    }

    public Color getParticleColor() {
        return Color.GRAY;
    }
    public int getParticleSize() {
        return 0;
    }
    public int getParticleSpeed() {
        return 0;
    }
    public int getParticleMaxLife() {
        return 0;
    }
    protected void spriteSetUp(){}

    protected void setAction() {}
    protected abstract void damageReaction(int damage);

    /**
     * Helper method to load animations from a sprite sheet.
     * @param sprites The full sprite sheet array
     * @param targetMap The EnumMap (animations or spriteShadow) to fill
     * @param dirs How many direction for movement (e.g., 4)
     */
    protected final void loadAnimation(BufferedImage[] sprites, Map<EntityDirection, BufferedImage[]> targetMap,
                                       EntityDirection[] dirs) {
        if (sprites == null) {
            log.warn("Sprite sheet is null!");
            return;
        }
        int pointer = 0;
        for (EntityDirection dir : dirs) {
            BufferedImage[] frames = new BufferedImage[dirs.length];
            for (int i = 0; i < dirs.length; i++) {
                if (pointer < sprites.length) {
                    frames[i] = sprites[pointer++];
                }
            }
            targetMap.put(dir, frames);
        }
    }

    public final int getEntityWidth() { return this.entityWidth; }
    public final int getEntityHeight() { return entityHeight; }
    public final int getWorldX() { return worldX; }
    public final int getWorldY() { return worldY; }
    public final void setWorldX(int worldX) { this.worldX = worldX; }
    public final void setWorldY(int worldY) { this.worldY = worldY; }
    public final int getCol() { return this.worldX / TILE_SIZE; }
    public final int getRow() { return this.worldY / TILE_SIZE; }

    public final Rectangle getAbsoluteSolidPosition() {
        Rectangle solidArea = new Rectangle();
        solidArea.x = this.worldX + this.solidArea.x;
        solidArea.y = this.worldY + this.solidArea.y;
        solidArea.width = this.solidArea.width;
        solidArea.height = this.solidArea.height;
        return solidArea;
    }

    public final Rectangle getSpriteAbsolutePosition() {
        Rectangle solidArea = new Rectangle();
        solidArea.x = this.worldX;
        solidArea.y = this.worldY;
        solidArea.width = this.entityWidth;
        solidArea.height = this.entityHeight;
        return solidArea;
    }

    public Entity getDrop(){
        return null;
    }
}
