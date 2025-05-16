package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_Coin extends Entity{

    public int projectile_WorldX = 0;
    public int projectile_WorldY = 0;
    int x = gp.tileSize;
    int y = 4*gp.tileSize;
    int ydiference = gp.tileSize/2;
    int projectileCounter = 0;
    int temp = 1;
    boolean stopProjectile = false;

    public OBJ_Coin(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        name = "Coin";
        hasShadow = true;
        hasAnimation = true;
        description = "Coin : it is currancy of this game.";
        entityWidth = gp.tileSize/2;
        entityHeight = gp.tileSize/2;
        down1 = setUp(ResPath.Objects.prePathCoin+"coinDown1", gp.tileSize/2, gp.tileSize/2);
        down2 = setUp(ResPath.Objects.prePathCoin+"coinDown2", gp.tileSize/2, gp.tileSize/2);
        down3 = setUp(ResPath.Objects.prePathCoin+"coinDown3", gp.tileSize/2, gp.tileSize/2);
        down4 = setUp(ResPath.Objects.prePathCoin+"coinDown2", gp.tileSize/2, gp.tileSize/2);

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 11*2;
        solidArea.height = 11*2;
    }
}
