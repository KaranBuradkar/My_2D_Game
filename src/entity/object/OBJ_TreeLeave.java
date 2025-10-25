package src.entity.object;

import src.entity.Entity;
import static src.utilz.enums.EntityDirection.DOWN;

import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_TreeLeave extends Entity {

    public OBJ_TreeLeave(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;
        
        this.type = EntityType.OBJECT;
        name = "tree leave";
        entityWidth = 16*5;
        entityHeight = 20*5;

        BufferedImage down1 = uTool.setUp(GameSpritePath.Objects.prePathTree+"newDesignLeaveTreeOvalCut", entityWidth, entityHeight);

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(DOWN, new BufferedImage[] {
                down1, down1, down1, down1
        });

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
    
}
