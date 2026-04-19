package src.entity.build;

import src.entity.Projectile;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.resource.paths.SpritePath;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class BUILD_Hut extends Projectile {

    GamePanel gp;

    public BUILD_Hut(GamePanel gp) {
        super(gp);
        this.gp = gp;

        collision = true;
        scaledSize = 1;
        entityWidth = GameConstant.TILE_SIZE * scaledSize;
        entityHeight = GameConstant.TILE_SIZE * scaledSize;

        name = "hut";
        BufferedImage down1 = uTool.setUp(SpritePath.Build.prePath + "hut", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1});

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
}
