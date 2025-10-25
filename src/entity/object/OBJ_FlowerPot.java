package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_FlowerPot extends Entity {

    public OBJ_FlowerPot(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        // this.collision = true;
        scaledSize = 3;
        this.entityWidth = 32 * scaledSize;
        this.entityHeight = 16* scaledSize;

        name = "flowerPot";
        BufferedImage down1 = uTool.setUp(GameSpritePath.Objects.prePath+"flowerPot000", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});

        solidArea.width = 0;
        solidArea.height = 0;
    }
}
