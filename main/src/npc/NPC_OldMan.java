package main.src.npc;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;
import main.src.utilz.ResPath;

public class NPC_OldMan extends Entity {

    public int actionLockCounter = 0;
    public NPC_OldMan(GamePanel gp) {
        super(gp);

        type = EntityType.NPC;
        hasShadow = true;
        speed = 1;

        // POSITION ATTRIBUTES
        scaledTimes = 2;
        entityWidth = 32 *scaledTimes;
        entityHeight = 32 * scaledTimes;
        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = entityWidth/2;
        solidArea.height = entityHeight;

        getImage();
        setDialogue();
    }

    public void getImage() {
        
        up1     =   setUp(ResPath.NPC.OldMan.prePath+"oldmanup_f1", entityWidth, entityHeight);
        up2     =   setUp(ResPath.NPC.OldMan.prePath+"oldmanup_f2", entityWidth, entityHeight);
        up3     =   setUp(ResPath.NPC.OldMan.prePath+"oldmanup_f3", entityWidth, entityHeight);
        up4     =   setUp(ResPath.NPC.OldMan.prePath+"oldmanup_f4", entityWidth, entityHeight);
        down1   = setUp(ResPath.NPC.OldMan.prePath+"oldmandown_f1", entityWidth, entityHeight);
        down2   = setUp(ResPath.NPC.OldMan.prePath+"oldmandown_f2", entityWidth, entityHeight);
        down3   = setUp(ResPath.NPC.OldMan.prePath+"oldmandown_f3", entityWidth, entityHeight);
        down4   = setUp(ResPath.NPC.OldMan.prePath+"oldmandown_f4", entityWidth, entityHeight);
        left1   = setUp(ResPath.NPC.OldMan.prePath+"oldmanleft_f1", entityWidth, entityHeight);
        left2   = setUp(ResPath.NPC.OldMan.prePath+"oldmanleft_f2", entityWidth, entityHeight);
        left3   = setUp(ResPath.NPC.OldMan.prePath+"oldmanleft_f3", entityWidth, entityHeight);
        left4   = setUp(ResPath.NPC.OldMan.prePath+"oldmanleft_f4", entityWidth, entityHeight);
        right1 = setUp(ResPath.NPC.OldMan.prePath+"oldmanright_f1", entityWidth, entityHeight);
        right2 = setUp(ResPath.NPC.OldMan.prePath+"oldmanright_f2", entityWidth, entityHeight);
        right3 = setUp(ResPath.NPC.OldMan.prePath+"oldmanright_f3", entityWidth, entityHeight);
        right4 = setUp(ResPath.NPC.OldMan.prePath+"oldmanright_f4", entityWidth, entityHeight);
    }

    public void setDialogue() {

        dialogues[0] = "Hello, Boy.";
        dialogues[1] = "So you have come to this island to find the \ntreasure.";
        dialogues[2] = "I used to be a great wizard but now... \nI'm a bit too old for taking an advanture.";
        dialogues[3] = "Well, good luck on you.";
    }

    // AI FOR OLDMAN MOVEMENTS
    public void setAction() {

        if(onPath == true) {
            int goalCol = 29;
            int goalRow = 21;

            searchPath(goalCol, goalRow);
        }
        else {
            actionLockCounter++;
            if(actionLockCounter == 120) {
                int i = gp.random.nextInt(100) + 1;
                if(i <= 25) {
                    direction = "up";
                } else if(i > 25 && i <= 50) {
                    direction = "down";
                } else if(i > 50 && i <= 75) {
                    direction = "left";
                } else if(i > 75 && i <= 100) {
                    direction = "right";
                } 
                actionLockCounter = 0;
            }
        }
    }

    public void speak() {
        super.speak();

        onPath = true;
    }
}