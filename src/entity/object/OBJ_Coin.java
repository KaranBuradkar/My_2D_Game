package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.DOWN;

public class OBJ_Coin extends Entity{

    public OBJ_Coin(GamePanel gp) {this(gp, 0, 0);}
    public OBJ_Coin(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        name = "Coin";
        hasShadow = true;
        hasAnimation = true;
        description = "Coin : it is currency of this game.";
        entityWidth = gp.tileSize/2;
        entityHeight = gp.tileSize/2;

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                DOWN,
                new BufferedImage[]{
                        uTool.setUp(GameSpritePath.Objects.prePathCoin+"coinDown1", gp.tileSize/2, gp.tileSize/2),
                        uTool.setUp(GameSpritePath.Objects.prePathCoin+"coinDown2", gp.tileSize/2, gp.tileSize/2),
                        uTool.setUp(GameSpritePath.Objects.prePathCoin+"coinDown3", gp.tileSize/2, gp.tileSize/2),
                        uTool.setUp(GameSpritePath.Objects.prePathCoin+"coinDown2", gp.tileSize/2, gp.tileSize/2)
                });

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 11*2;
        solidArea.height = 11*2;
    }
}
