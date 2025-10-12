package src.build;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.ResPath;

public class BUILD_Build1 extends Entity{
    
    public BUILD_Build1(GamePanel gp) {
        super(gp);

        collision = true;
        scaledTimes = 8;
        entityWidth = 48*scaledTimes;
        entityHeight = 64*scaledTimes;

        name = "build";
        down1 = setUp(ResPath.Build.prePath + "build1", entityWidth, entityHeight);

        solidArea.x = 6*scaledTimes;
        solidArea.y = 45*scaledTimes;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 33*scaledTimes;
        solidArea.height = (19)*scaledTimes;
    } 

}
