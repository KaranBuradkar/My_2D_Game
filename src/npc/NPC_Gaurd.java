package src.npc;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.EntityType;
import src.utilz.ResPath;

public class NPC_Gaurd extends Entity {
    
    public NPC_Gaurd(GamePanel gp) {
        super(gp);
        type = EntityType.NPC;
        hasShadow = true;
        speed = 0;

        // POSITION ATTRIBUTES
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;
        solidArea.x = 16;
        solidArea.y = 24;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 32;
        solidArea.height = 22;

        getImages();
    }

    public void getImages() {
        down1 = setUp(ResPath.NPC.Guard.prePath+"gaurd1", entityWidth, entityHeight);
        down2 = setUp(ResPath.NPC.Guard.prePath+"gaurd2", entityWidth, entityHeight);
        down3 = setUp(ResPath.NPC.Guard.prePath+"gaurd2", entityWidth, entityHeight);
        down4 = setUp(ResPath.NPC.Guard.prePath+"gaurd1", entityWidth, entityHeight);
    }

    public void speak() {
        super.speak();
    }
}
