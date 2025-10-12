package src.object;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.EntityType;
import src.utilz.ResPath;

public class OBJ_CraftTable extends Entity { 

    public OBJ_CraftTable(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        collision = true;
        name = "CraftTable";
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        down1 = setUp(ResPath.Objects.prePath+"craftTable", entityWidth, entityHeight);
        description = "[CraftTable]\nYou Craft Anything.";
        lightRadius = 400;
    }
    GamePanel gp;

}

