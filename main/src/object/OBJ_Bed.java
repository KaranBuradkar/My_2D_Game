package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_Bed extends Entity{
    public OBJ_Bed(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        scaledTimes = 2;
        this.entityWidth = (gp.tileSize/2)*scaledTimes;
        this.entityHeight = (gp.tileSize)*scaledTimes;

        name = "Bed";
        down1 = setUp(ResPath.Objects.prePath+"bed4", entityWidth, entityHeight);

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
}
