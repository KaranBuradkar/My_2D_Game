package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_Chair extends Entity{
    public OBJ_Chair(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        this.collision = true;
        scaledSize = 3;
        this.entityWidth = 13* scaledSize;
        this.entityHeight = 18* scaledSize;

        name = "chair";
        BufferedImage down1 = uTool.setUp(GameSpritePath.Objects.prePath+"chair0", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
}

