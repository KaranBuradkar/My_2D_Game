package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_Chair extends Entity{
    public OBJ_Chair(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        this.collision = true;
        scaledTimes = 3;
        this.entityWidth = 13*scaledTimes;
        this.entityHeight = 18*scaledTimes;

        name = "chair";
        down1 = setUp(ResPath.Objects.prePath+"chair0", entityWidth, entityHeight);

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth;
        solidArea.height = entityHeight;
    }
}

