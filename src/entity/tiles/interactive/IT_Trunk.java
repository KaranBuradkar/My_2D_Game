package src.entity.tiles.interactive;

import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class IT_Trunk extends InteractiveTile {

    public IT_Trunk(GamePanel gp, int col, int row) {
        super(gp, col, row);
        this.gp = gp;

        this.worldX = gp.tileSize * col;
        this.worldY = gp.tileSize * row;
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        BufferedImage down1 = uTool.setUp(GameSpritePath.iTile.prePath + "trunk", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1});

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    } 

}
