package src.entity.object;

import src.entity.Entity;
import src.main.GamePanel;

public class Item extends Entity {
//    public int attackValue;
//    public int knockBackPower = 0;
//    public int defenseValue;
//    public String description = "item";
//    public int useCost;
//    public int lightRadius;

    public Item(GamePanel gp) { this(gp, 0, 0); }
    public Item(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;
    }
}
