package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_Sward_Normal extends Entity{

    public OBJ_Sward_Normal(GamePanel gp) { this(gp, 0, 0); }
    public OBJ_Sward_Normal(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        name = "Normal Sward";
        description = name+" : use to damage monster.";
        this.type = EntityType.OBJECT;
        this.attack = 1;
        this.knockBackPower = 4;
        this.scaledSize = 3;
        this.entityWidth = 16;
        this.entityHeight = gp.tileSize;
        BufferedImage down1 = uTool.setUp(GameSpritePath.Objects.prePath+"sward", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1, down1, down1, down1});

        attackValue = 2;

        solidArea.x = 3;
        solidArea.y = 1 * 3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 8;
        solidArea.height = 40;
    }
}
