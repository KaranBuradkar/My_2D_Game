package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_Shield_Normal extends Entity{
    public OBJ_Shield_Normal(GamePanel gp) {
        super(gp);

        name = "Normal Shield";
        description = "Normal Shield : use to reduce monster damage.";
        this.type = EntityType.OBJECT;
        this.scaledTimes = 2;
        this.entityWidth = 16 * scaledTimes;
        this.entityHeight = 16 * scaledTimes;
        down1 = setUp(ResPath.Objects.prePath+"normalShield", entityWidth, entityHeight);
        down2 = setUp(ResPath.Objects.prePath+"normalShield", entityWidth, entityHeight);
        down3 = setUp(ResPath.Objects.prePath+"normalShield", entityWidth, entityHeight);
        down4 = setUp(ResPath.Objects.prePath+"normalShield", entityWidth, entityHeight);
        defenseValue = 1;

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 15 * scaledTimes;
        solidArea.height = 15 * scaledTimes;
    }
}
