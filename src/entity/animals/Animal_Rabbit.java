package src.entity.animals;

import src.entity.Entity;
import src.entity.object.OBJ_Coin;
import src.storage.SpriteStorage;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

public class Animal_Rabbit extends Animal {

    public Animal_Rabbit(GamePanel gp, int worldX, int worldY) {
        super(gp);

        this.worldX = worldX;
        this.worldY = worldY;

        name = "rabbit";
        hasShadow = true;
        speed = 2;
        maxLife = 4;
        life = maxLife;
        attack = 2;
        defense = 0;
        exp = 2;

        solidArea.x = 5 * GameConstant.SCALE;
        solidArea.y = 6 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 8 * GameConstant.SCALE;
        solidArea.height = 8 * GameConstant.SCALE;

        this.type = EntityType.RABBIT;

        entityWidth = solidArea.x + solidArea.width;
        entityHeight = solidArea.y + solidArea.height;

        spriteSetUp();
        setAction();
    }

    public void spriteSetUp() {
        animations = new EnumMap<>(EntityDirection.class);
        EntityDirection[] dirs = {RIGHT, LEFT, DOWN, UP};
        loadAnimation(SpriteStorage.BABY_RABBIT, animations, dirs);
    }

    @Override
    public Entity getDrop() {
        return new OBJ_Coin(gp, worldX + entityWidth / 2, worldY + entityHeight / 2);
    }
}
