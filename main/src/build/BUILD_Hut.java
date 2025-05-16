package main.src.build;

import main.src.entity.Projectile;
import main.src.main.GamePanel;

public class BUILD_Hut extends Projectile {

    GamePanel gp;

    public BUILD_Hut(GamePanel gp) {
        super(gp);
        this.gp = gp;

        collision = true;
        scaledTimes = 1;
        entityWidth = gp.tileSize * scaledTimes;
        entityHeight = gp.tileSize * scaledTimes;

        name = "hut";
        down1 = setUp("/main/res/build/hut", entityWidth, entityHeight);

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
}
