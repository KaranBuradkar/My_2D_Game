package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.utilz.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_Bed extends Item {
    public OBJ_Bed(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        scaledSize = 2;
        this.entityWidth = (gp.tileSize/2)* scaledSize;
        this.entityHeight = (gp.tileSize)* scaledSize;

        name = "Bed";
        BufferedImage down1 = uTool.setUp(GameSpritePath.Objects.prePath+"bed4", entityWidth, entityHeight);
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
