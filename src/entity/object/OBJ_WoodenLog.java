package src.entity.object;

import src.entity.Entity;
import src.main.GamePanel;
import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_WoodenLog extends Entity {
    public OBJ_WoodenLog(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        this.collision = true;

        this.entityWidth = 13* scaledSize;
        this.entityHeight = 18* scaledSize;

        name = "chair";
        animations = new EnumMap<>(EntityDirection.class);
        BufferedImage[] image = SpriteStorage.WOODEN_LOG;
        assert image != null;
        animations.put(EntityDirection.DOWN, new BufferedImage[]{image[0]});
        loadAnimation(image, animations, new EntityDirection[]{EntityDirection.DOWN});

        solidArea.x = GameConstant.SCALE /2;
        solidArea.y = 4 * GameConstant.SCALE/2;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 14 * GameConstant.SCALE/2;
        solidArea.height = 8 * GameConstant.SCALE/2;
    }
}
