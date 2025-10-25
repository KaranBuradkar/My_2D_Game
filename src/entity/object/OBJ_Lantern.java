package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_Lantern extends Entity { 

    public OBJ_Lantern(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        collision = true;
        name = "lantern";
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        BufferedImage down1 = uTool.setUp(GameSpritePath.Objects.prePath+"Lanturn", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});
        description = "[Lantern]\nIlluminates your \nsurroundings.";
        lightRadius = 400;
    }
    GamePanel gp;

}
