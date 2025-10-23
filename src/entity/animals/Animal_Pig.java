package src.entity.animals;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.storage.SpriteStorage;
import src.utilz.enums.EntityType;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;
import static src.utilz.enums.EntityDirection.IDEAL;
import static src.utilz.enums.EntityDirection.RIGHT;

public class Animal_Pig extends Entity {

    public Animal_Pig(GamePanel gp, int worldX, int worldY) {
        super(gp);

        type = EntityType.ANIMAL;
        name = "pig";
        hasShadow = true;
        canJump = false;
        speed = 2;
        maxLife = 6;
        life = maxLife;
        attack = 2;
        defense = 0;
        exp = 2;

        this.worldX = worldX;
        this.worldY = worldY;

        entityWidth = 32*2;
        entityHeight = 32*2;

        solidArea.x = 3*3;
        solidArea.y = 8*3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 13*3;
        solidArea.height = 8*3;

        actionLockCounter = 120;

        getImages();
        setAction();
    }

    public void getImages() {

        BufferedImage[] sprits = SpriteStorage.CHICKEN_WALK;
        int pointer = 0;

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(
                DOWN,
                new BufferedImage[]{
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++]
                });
        animations.put(
                UP,
                new BufferedImage[]{
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++]
                });

        animations.put(
                LEFT,
                new BufferedImage[]{
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++]
                });

        animations.put(
                RIGHT,
                new BufferedImage[]{
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer++],
                        sprits[pointer]
                });

        sprits = SpriteStorage.CHICKEN_WALK_SHADOW;

        for (int i=0; i < shadowSprite.length; i++) {
            if (sprits[i] != null) shadowSprite[i] = sprits[i];
        }

        sprits = SpriteStorage.CHICKEN_EAT;
        pointer = 0;
        for (int j = 0; j < eatingSprite.length; j++) {
            for (int i = 0; i < eatingSprite[0].length; i++) {
                if (sprits[pointer] != null) eatingSprite[j][i] = sprits[pointer++];
            }
        }


        log.info("chicken sprite loaded.");
    }

    public void setAction() {
        actionLockCounter++;
        if(actionLockCounter >= 120) {
            int i = gp.random.nextInt(120) + 1;
            if(i <= 25) {
                direction = UP;
            } else if(i <= 50) {
                direction = DOWN;
            } else if(i <= 75) {
                direction = LEFT;
            } else if (i <= 100){
                direction = RIGHT;
            }
            else {
                direction = IDEAL;
            }
            actionLockCounter = 0;
        }
    }

    protected void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {
        int index = Math.max(0, Math.min(spriteNum - 1, shadowSprite.length - 1));
        if (shadowSprite[index] != null) {
            if (direction != IDEAL) g2.drawImage(shadowSprite[index], screenX, screenY, null);
            else g2.drawImage(shadowSprite[0], screenX, screenY, null);
        }
    }
}
