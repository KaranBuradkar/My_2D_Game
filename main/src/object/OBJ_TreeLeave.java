package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_TreeLeave extends Entity {

    public OBJ_TreeLeave(GamePanel gp) {
        super(gp);
        
        this.type = EntityType.OBJECT;
        name = "treeleave";
        entityWidth = 16*5;
        entityHeight = 20*5;

        down1 = setUp(ResPath.Objects.prePathTree+"newDesignLeaveTreeOvalCut", entityWidth, entityHeight);
        down2 = down1;
        down3 = down1;
        down4 = down1;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
    
}
