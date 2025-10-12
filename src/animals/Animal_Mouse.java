package src.animals;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.EntityType;

import static src.utilz.EntityDirection.*;

public class Animal_Mouse extends Entity{

    public Animal_Mouse(GamePanel gp) {
        super(gp);

        type = EntityType.ANIMAL;
        name= "mouse";
        hasShadow = true;
        speed = 1;
        maxLife = 4;
        life = maxLife;
        attack = 2;
        defense = 0;
        exp = 2;

        solidArea.x = 3;
        solidArea.y = 11;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 18;
        solidArea.height = 13;
        actionLockCounter = 120;

        entityWidth = gp.tileSize/2;
        entityHeight = gp.tileSize/2;

        getImages();
        setAction();
    }

    public void getImages() {
        final String prePath = "/res/animals/mouse/";
        up1 = setUp(prePath+"mouseLeft1", entityWidth, entityHeight);
        up2 = setUp(prePath+"mouseLeft2", entityWidth, entityHeight);
        up3 = setUp(prePath+"mouseLeft3", entityWidth, entityHeight);
        up4 = setUp(prePath+"mouseLeft2", entityWidth, entityHeight);
        left1 = setUp(prePath+"mouseLeft1", entityWidth, entityHeight);
        left2 = setUp(prePath+"mouseLeft2", entityWidth, entityHeight);
        left3 = setUp(prePath+"mouseLeft3", entityWidth, entityHeight);
        left4 = setUp(prePath+"mouseLeft2", entityWidth, entityHeight);
        right1 = setUp(prePath+"mouseRight1", entityWidth, entityHeight);
        right2 = setUp(prePath+"mouseRight2", entityWidth, entityHeight);
        right3 = setUp(prePath+"mouseRight3", entityWidth, entityHeight);
        right4 = setUp(prePath+"mouseRight2", entityWidth, entityHeight);
        down1 = setUp(prePath+"mouseLeft1", entityWidth, entityHeight);
        down2 = setUp(prePath+"mouseLeft2", entityWidth, entityHeight);
        down3 = setUp(prePath+"mouseLeft3", entityWidth, entityHeight);
        down4 = setUp(prePath+"mouseLeft2", entityWidth, entityHeight);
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
