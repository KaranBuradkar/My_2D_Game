package src.entity.object;

import src.entity.Entity;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.SpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_SlimeBall extends Entity {

    public OBJ_SlimeBall(GamePanel gp) {
        this(gp, 0, 0);
    }

    public OBJ_SlimeBall(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        name = "Slime Ball";
        description = name + " : use to \ncraft new items.";
        entityWidth = GameConstant.TILE_SIZE * 2 / 3;
        entityHeight = GameConstant.TILE_SIZE * 2 / 3;
        BufferedImage down1 = uTool.setUp(SpritePath.Objects.prePath + "slimeBall", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 11 * 2;
        solidArea.height = 11 * 2;
    }
}
