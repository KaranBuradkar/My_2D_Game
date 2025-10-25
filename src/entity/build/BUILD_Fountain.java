package src.entity.build;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class BUILD_Fountain extends Entity {
    
    public BUILD_Fountain(GamePanel gp) {
        super(gp);

        collision = true;
        name = "fountain";
        hasAnimation = true;
        scaledSize = 8;
        entityWidth = 64 * 6;
        entityHeight = 64 * 6;

        String prePath = GameSpritePath.Build.prePath + "Fountain/";
        BufferedImage down1 = uTool.setUp(prePath+"f1", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1});
        
        solidAreaDefaultX = solidArea.x + 8*6;
        solidAreaDefaultY = solidArea.y + 10*6;
        solidArea.width = 49*6;
        solidArea.height = 53*6;
    } 

}
