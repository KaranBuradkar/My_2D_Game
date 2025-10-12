package src.build;

import src.entity.Projectile;
import src.main.GamePanel;
import src.utilz.ResPath;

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
        down1 = setUp(ResPath.Build.prePath + "hut", entityWidth, entityHeight);

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
}
