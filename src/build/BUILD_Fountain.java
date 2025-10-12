package src.build;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.ResPath;

public class BUILD_Fountain extends Entity {
    
    public BUILD_Fountain(GamePanel gp) {
        super(gp);

        collision = true;
        name = "fountain";
        hasAnimation = true;
        scaledTimes = 8;
        entityWidth = 64 * 6;
        entityHeight = 64 * 6;

        String prePath = ResPath.Build.prePath + "Fountain/";
        down1 = setUp(prePath+"f1", entityWidth, entityHeight);
        down2 = setUp(prePath+"f2", entityWidth, entityHeight);
        down3 = setUp(prePath+"f3", entityWidth, entityHeight);
        down4 = setUp(prePath+"f4", entityWidth, entityHeight);
        
        solidAreaDefaultX = solidArea.x + 8*6;
        solidAreaDefaultY = solidArea.y + 10*6;
        solidArea.width = 49*6;
        solidArea.height = 53*6;
    } 

}
