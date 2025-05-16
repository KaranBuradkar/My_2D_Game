package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.ResPath;

public class OBJ_Null extends Entity{
    public OBJ_Null(GamePanel gp) {
        super(gp);

        name = "null";
        description = "Null : represent nothing.";
        down1 = setUp(ResPath.Objects.prePath+"null", gp.tileSize, gp.tileSize);
        defenseValue = 0;
        attackValue = 1;
    }
}
