package src.entity.object;

import src.entity.Entity;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.SpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_Null extends Entity{

    public OBJ_Null(GamePanel gp) {this(gp, 0, 0);}
    public OBJ_Null(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        name = "null";
        description = "Null : represent nothing.";
        BufferedImage down1 = uTool.setUp(SpritePath.Objects.prePath+"null", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});
        defenseValue = 0;
        attackValue = 1;
    }
}
