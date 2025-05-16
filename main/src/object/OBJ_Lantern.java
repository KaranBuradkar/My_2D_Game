package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_Lantern extends Entity { 

    public OBJ_Lantern(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        collision = true;
        name = "lantern";
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        down1 = setUp(ResPath.Objects.prePath+"Lanturn", entityWidth, entityHeight);
        description = "[Lantern]\nIlluminates your \nsurroundings.";
        lightRadius = 400;
    }
    GamePanel gp;

}
