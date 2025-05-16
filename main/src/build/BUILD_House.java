package main.src.build;

import main.src.entity.Entity;
import main.src.main.GamePanel;

public class BUILD_House extends Entity{

    public BUILD_House(GamePanel gp) {
        super(gp);
        
        collision = true;
        scaledTimes = 4;
        entityWidth = 64 * scaledTimes;
        entityHeight = 64 * scaledTimes;

        name = "hut";
        down1 = setUp("/main/res/build/house001Red", entityWidth, entityHeight);

        solidArea.x = 6 * scaledTimes;
        solidArea.y = 30 * scaledTimes;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 50 * scaledTimes;
        solidArea.height = 24 * scaledTimes;
    }

}
