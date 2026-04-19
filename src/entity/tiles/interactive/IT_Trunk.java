package src.entity.tiles.interactive;

import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class IT_Trunk extends InteractiveTile {

    public IT_Trunk(GamePanel gp, int col, int row) {
        super(gp, col, row);

        this.worldX = GameConstant.TILE_SIZE * col;
        this.worldY = GameConstant.TILE_SIZE * row;
        entityWidth = GameConstant.TILE_SIZE;
        entityHeight = GameConstant.TILE_SIZE;

        animations = new EnumMap<>(EntityDirection.class);
        assert SpriteStorage.TREE != null;
        BufferedImage[] sprites = {SpriteStorage.TREE[1]};
        loadAnimation(sprites, animations, new EntityDirection[]{EntityDirection.DOWN});

        solidArea.x = 5 * GameConstant.SCALE;
        solidArea.y = 20 * GameConstant.SCALE;
        solidArea.width = 6 * GameConstant.SCALE;
        solidArea.height = 12 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }
}
