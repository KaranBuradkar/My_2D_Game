package main.src.animals;

import main.src.entity.Entity;
import main.src.main.GamePanel;
import main.src.utilz.EntityType;

public class Animal_Rabbit extends Entity{

    public Animal_Rabbit(GamePanel gp) {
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

        final String prePath = "/main/res/animals/rabbit/";
        up1 =    setUp(prePath+"idelright1", entityWidth, entityHeight);
        up2 =    setUp(prePath+"rightJump1", entityWidth, entityHeight);
        up3 =    setUp(prePath+"idelright1", entityWidth, entityHeight);
        up4 =    setUp(prePath+"rightJump2", entityWidth, entityHeight);
        left1 =  setUp(prePath+"idelleft1",  entityWidth, entityHeight);
        left2 =  setUp(prePath+"leftjump1",  entityWidth, entityHeight);
        left3 =  setUp(prePath+"leftjump2",  entityWidth, entityHeight);
        left4 =  setUp(prePath+"idelleft1",  entityWidth, entityHeight);
        right1 = setUp(prePath+"idelright1", entityWidth, entityHeight);
        right2 = setUp(prePath+"rightJump1", entityWidth, entityHeight);
        right3 = setUp(prePath+"rightJump2", entityWidth, entityHeight);
        right4 = setUp(prePath+"idelright1", entityWidth, entityHeight);
        down1 =  setUp(prePath+"idelleft1",  entityWidth, entityHeight);
        down2 =  setUp(prePath+"leftjump1",  entityWidth, entityHeight);
        down3 =  setUp(prePath+"idelleft1",  entityWidth, entityHeight);
        down4 =  setUp(prePath+"leftjump2",  entityWidth, entityHeight);
    }

    public void setAction() {

        actionLockCounter++;
        if(actionLockCounter >= 120) {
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
