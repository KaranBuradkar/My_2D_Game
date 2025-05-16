package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_FlowerPot extends Entity {

    public OBJ_FlowerPot(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        // this.collision = true;
        scaledTimes = 3;
        this.entityWidth = 32 * scaledTimes;
        this.entityHeight = 16*scaledTimes;

        name = "flowerPot";
        down1 = setUp(ResPath.Objects.prePath+"flowerPot000", entityWidth, entityHeight);

        solidArea.width = 0;
        solidArea.height = 0;
    }
}
