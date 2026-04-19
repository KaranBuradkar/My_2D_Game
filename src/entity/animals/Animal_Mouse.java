package src.entity.animals;

import src.entity.Entity;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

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

        entityWidth = GameConstant.TILE_SIZE/2;
        entityHeight = GameConstant.TILE_SIZE/2;

        getImages();
        setAction();
    }

    public void getImages() {

        final String prePath = "/res/animals/mouse/";

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                DOWN,
                new BufferedImage[]{
                        uTool.setUp(prePath+"mouseLeft1", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft2", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft3", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft2", entityWidth, entityHeight)
                });
        animations.put(
                UP,
                new BufferedImage[]{
                        uTool.setUp(prePath+"mouseLeft1", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft2", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft3", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft2", entityWidth, entityHeight)
                });

        animations.put(
                LEFT,
                new BufferedImage[]{
                        uTool.setUp(prePath+"mouseLeft1", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft2", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft3", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseLeft2", entityWidth, entityHeight)
                });

        animations.put(
                RIGHT,
                new BufferedImage[]{
                        uTool.setUp(prePath+"mouseRight1", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseRight2", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseRight3", entityWidth, entityHeight),
                        uTool.setUp(prePath+"mouseRight2", entityWidth, entityHeight)
                });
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
