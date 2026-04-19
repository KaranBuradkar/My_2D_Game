package src.entity.object;

import src.entity.Entity;
import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.DOWN;

public class OBJ_Coin extends Entity {

    public OBJ_Coin(GamePanel gp) {this(gp, 0, 0);}
    public OBJ_Coin(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        this.type = EntityType.OBJECT;
        name = "Coin";
        hasShadow = true;
        description = "Coin : it is currency of \nthis game.";
        direction = DOWN;

        entityWidth = GameConstant.TILE_SIZE/3;
        entityHeight = GameConstant.TILE_SIZE/3;

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;

        animations = new EnumMap<>(EntityDirection.class);
        BufferedImage[] coin = SpriteStorage.COIN;
        loadAnimation(coin, animations, new EntityDirection[]{DOWN});
    }
}
