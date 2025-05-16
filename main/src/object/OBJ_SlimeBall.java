package main.src.object;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class OBJ_SlimeBall extends Entity{

    public int projectile_WorldX = 0;
    public int projectile_WorldY = 0;
    int x = gp.tileSize;
    int y = 4*gp.tileSize;
    int ydiference = gp.tileSize/2;
    int projectileCounter = 0;
    int temp = 1;
    boolean stopProjectile = false;

    public OBJ_SlimeBall(GamePanel gp) {
        super(gp);

        this.type = EntityType.OBJECT;
        name = "Slime Ball";
        description = name+" : use to craft new items.";
        entityWidth = gp.tileSize/2;
        entityHeight = gp.tileSize/2;
        down1 = setUp(ResPath.Objects.prePath+"slimeBall", gp.tileSize, gp.tileSize);
        down2 = down1;
        down3 = down1;
        down4 = down1;

        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 11*2;
        solidArea.height = 11*2;
    }

    // ITEM COUNT MODIFICATIONS
    public void increment() {
        itemCount++;
    }
    public void decrement(){
        itemCount--;
    }
    public int getCount(){ return itemCount;}
}
