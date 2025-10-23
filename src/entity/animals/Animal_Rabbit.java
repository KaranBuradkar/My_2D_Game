package src.entity.animals;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

public class Animal_Rabbit extends Entity{

    public Animal_Rabbit(GamePanel gp) {
        this(gp, 10, 10);
    }

    public Animal_Rabbit(GamePanel gp, int worldX, int worldY) {
        super(gp);

        type = EntityType.ANIMAL;
        name = "rabbit";
        hasShadow = true;
        canJump = true;
        speed = 1;
        maxLife = 4;
        life = maxLife;
        attack = 2;
        defense = 0;
        exp = 2;

        solidArea.x = 3*3;
        solidArea.y = 8*3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 13*3;
        solidArea.height = 8*3;

        entityWidth = solidArea.x + solidArea.width;
        entityHeight = solidArea.y + solidArea.height;

        actionLockCounter = 120;

        getImages();
        setAction();
    }

    public void getImages() {

        final String prePath = "/res/animals/rabbit/";

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(DOWN, new BufferedImage[] {
                uTool.setUp(prePath+"idelleft1",  entityWidth, entityHeight),
                uTool.setUp(prePath+"idelleft1",  entityWidth, entityHeight),
                uTool.setUp(prePath+"leftjump2",  entityWidth, entityHeight),
                uTool.setUp(prePath+"leftjump2",  entityWidth, entityHeight)
        });
//        up1 =    uTool.setUp(prePath+"idelright1", entityWidth, entityHeight);
//        up2 =    uTool.setUp(prePath+"rightJump1", entityWidth, entityHeight);
//        up3 =    uTool.setUp(prePath+"idelright1", entityWidth, entityHeight);
//        up4 =    uTool.setUp(prePath+"rightJump2", entityWidth, entityHeight);
//        left1 =  uTool.setUp(prePath+"idelleft1",  entityWidth, entityHeight);
//        left2 =  uTool.setUp(prePath+"leftjump1",  entityWidth, entityHeight);
//        left3 =  uTool.setUp(prePath+"leftjump2",  entityWidth, entityHeight);
//        left4 =  uTool.setUp(prePath+"idelleft1",  entityWidth, entityHeight);
//        right1 = uTool.setUp(prePath+"idelright1", entityWidth, entityHeight);
//        right2 = uTool.setUp(prePath+"rightJump1", entityWidth, entityHeight);
//        right3 = uTool.setUp(prePath+"rightJump2", entityWidth, entityHeight);
//        right4 = uTool.setUp(prePath+"idelright1", entityWidth, entityHeight);
//        down1 =  uTool.setUp(prePath+"idelleft1",  entityWidth, entityHeight);
//        down2 =  uTool.setUp(prePath+"leftjump1",  entityWidth, entityHeight);
//        down3 =  uTool.setUp(prePath+"idelleft1",  entityWidth, entityHeight);
//        down4 =  uTool.setUp(prePath+"leftjump2",  entityWidth, entityHeight);
    }

    public void setAction() {
        actionLockCounter++;
        if(actionLockCounter >= 120) {
            int i = gp.random.nextInt(100) + 1;
            if(i <= 25) {
                direction = UP;
            } else if(i <= 50) {
                direction = DOWN;
            } else if(i <= 75) {
                direction = LEFT;
            } else {
                direction = RIGHT;
            }
            actionLockCounter = 0;
        }
    }
    
}
