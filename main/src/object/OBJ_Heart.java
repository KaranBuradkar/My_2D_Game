package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.ResPath;

public class OBJ_Heart extends Entity {

    public OBJ_Heart(GamePanel gp) {
        super(gp);

        name = "Heart";
        image0 = setUp(ResPath.Objects.prePath+"full_heart", gp.tileSize, gp.tileSize);
        image1 = setUp(ResPath.Objects.prePath+"half_heart", gp.tileSize, gp.tileSize);
        image2 = setUp(ResPath.Objects.prePath+"blank_heart", gp.tileSize, gp.tileSize);
    }
}
