package src.entity.object;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.storage.SpriteStorage;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class OBJ_Heart extends Entity {

    public OBJ_Heart(GamePanel gp) {
        super(gp);

        name = "Heart";

        BufferedImage[] images = SpriteStorage.HEART_IMAGES;
        int ptr = 0;

        animations = new EnumMap<>(EntityDirection.class);
        assert images != null;
        animations.put(EntityDirection.DOWN, new BufferedImage[]{
                images[ptr++],
                images[ptr],
                images[ptr],
                images[0]
        });
    }
}
