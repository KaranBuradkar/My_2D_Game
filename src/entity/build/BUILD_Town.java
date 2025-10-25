package src.entity.build;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;

public class BUILD_Town extends Entity{
    
    public BUILD_Town(GamePanel gp) {
        super(gp);

        collision = true;
        scaledSize = 5;
        entityWidth = 77*3;
        entityHeight = 70*3;

        name = "Town";
        animations.put(EntityDirection.DOWN, new BufferedImage[]{uTool.setUp(GameSpritePath.Build.prePath + "town/1stTown", entityWidth, entityHeight)});

        solidArea.x = (5)*3;
        solidArea.y = (16)*3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = (67)*3;
        solidArea.height = (50)*3;
    } 

}
