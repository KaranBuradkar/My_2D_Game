package src.entity.npc;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class NPC_Guard extends Entity {
    
    public NPC_Guard(GamePanel gp, int worldX, int worldY) {
        super(gp);
        type = EntityType.NPC;
        hasShadow = true;
        speed = 0;

        this.worldX = worldX;
        this.worldY = worldY;

        // POSITION ATTRIBUTES
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;
        solidArea.x = 16;
        solidArea.y = 24;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 32;
        solidArea.height = 22;

        getImages();
    }

    public void getImages() {
        BufferedImage down1 = uTool.setUp(GameSpritePath.NPC.Guard.prePath+"gaurd1", entityWidth, entityHeight);
        BufferedImage down2 = uTool.setUp(GameSpritePath.NPC.Guard.prePath+"gaurd1", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down2, down2, down1});
    }

    public void speak() {
        super.speak();
    }
}
