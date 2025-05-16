package main.src.object;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.ResPath;

public class OBJ_Tree extends Entity {

    public OBJ_Tree(GamePanel gp) {
        super(gp);
        
        name = "tree";
        hasAnimation = true;
        hasShadow = true;
        scaledTimes = 7;
        entityWidth = 32*5;
        entityHeight = 64*5;
        down1 = setUp(ResPath.Objects.prePathTree+"tree_f1", entityWidth, entityHeight);
        down2 = setUp(ResPath.Objects.prePathTree+"tree_f2", entityWidth, entityHeight);
        down3 = setUp(ResPath.Objects.prePathTree+"tree_f3", entityWidth, entityHeight);
        down4 = setUp(ResPath.Objects.prePathTree+"tree_f4", entityWidth, entityHeight);
        image0 = setUp(ResPath.Objects.prePathTree+"treeShadow", 33*5, 13*5);

        solidArea.x = 9*5;
        solidArea.y = 52*5;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 14*5;
        solidArea.height = 8*5;
    }
    
    public void showAnimation() {
        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > 60) {
            if(spriteNum == 1) {
                spriteNum = 2;
            } else if(spriteNum == 2) {
                spriteNum = 3;
            } else if(spriteNum == 3) {
                spriteNum = 4;
            } else if(spriteNum == 4) {
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }

    public void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {
        int shadowScreenX = screenX;
        int shadowScreenY = screenY + 54*5-5;

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
        g2.setColor(Color.black);
        g2.drawImage(image0, shadowScreenX, shadowScreenY, null);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }
}
