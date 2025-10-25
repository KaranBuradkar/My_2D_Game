package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.DOWN;

public class OBJ_Shield_Normal extends Entity{

    public OBJ_Shield_Normal(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        name = "Normal Shield";
        description = "Normal Shield : use to reduce monster damage.";
        this.type = EntityType.OBJECT;
        this.scaledSize = 2;
        this.entityWidth = 16 * scaledSize;
        this.entityHeight = 16 * scaledSize;

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                DOWN,
                new BufferedImage[]{
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"rock", entityWidth, entityHeight),
                        uTool.setUp(GameSpritePath.Objects.prePathFireball+"rock2",entityWidth, entityHeight)                       ,
                });

        defenseValue = 1;

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 15 * scaledSize;
        solidArea.height = 15 * scaledSize;
    }

    public OBJ_Shield_Normal(GamePanel gp) {
        this(gp, 0, 0);
    }
}
