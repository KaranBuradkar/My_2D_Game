package src.object;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.EntityType;
import src.utilz.ResPath;

public class OBJ_Sward_Normal extends Entity{
    public OBJ_Sward_Normal(GamePanel gp) {
        super(gp);

        name = "Normal Sward";
        description = name+" : use to damage monster.";
        this.type = EntityType.OBJECT;
        this.attack = 1;
        this.knockBackPower = 4;
        this.scaledTimes = 3;
        this.entityWidth = 16;
        this.entityHeight = gp.tileSize;
        down1 = setUp(ResPath.Objects.prePath+"sward", entityWidth, entityHeight);
        down2 = down1;

        attackValue = 2;

        solidArea.x = 3;
        solidArea.y = 1 * 3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 8;
        solidArea.height = 40;
    }
}
