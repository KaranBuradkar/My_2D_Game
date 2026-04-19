package src.entity.newSystem;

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
        solidArea.y = 23 * GameConstant.SCALE;
        solidArea.width = 6 * GameConstant.SCALE;
        solidArea.height = 9 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }

    @Override
    public InteractiveTile cloneEntity(int col, int row) {
        IT_Trunk clone = new IT_Trunk(gp, col, row);
        return null;
    }

    // Register prototype when game starts
    public static void registerPrototype(GamePanel gp) {
        IT_Trunk proto = new IT_Trunk(gp, 0, 0);
//        InteractiveTileFactory.registerPrototype("IT_Trunk", proto);
    }
}
