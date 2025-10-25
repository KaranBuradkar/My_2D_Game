package src.entity.build;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class BUILD_Build1 extends Entity{
    
    public BUILD_Build1(GamePanel gp) {
        super(gp);

        collision = true;
        scaledSize = 8;
        entityWidth = 48* scaledSize;
        entityHeight = 64* scaledSize;

        name = "build";
        BufferedImage down1 = uTool.setUp(GameSpritePath.Build.prePath + "build1", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1});

        solidArea.x = 6* scaledSize;
        solidArea.y = 45* scaledSize;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 33* scaledSize;
        solidArea.height = (19)* scaledSize;
    } 

}
