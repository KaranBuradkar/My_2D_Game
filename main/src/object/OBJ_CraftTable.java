package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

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

