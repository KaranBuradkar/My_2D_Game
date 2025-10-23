package src.entity.npc;

import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.storage.SpriteStorage;
import src.utilz.CustomLogging;
import src.utilz.enums.EntityType;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

public class NPC_OldMan extends Entity {

    private final CustomLogging log = CustomLogging.instance(this.getClass().getName());

    public NPC_OldMan(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;

        type = EntityType.NPC;
        hasShadow = true;
        speed = 1;

        // POSITION ATTRIBUTES
        scaledSize = 2;
        entityWidth = 32 * scaledSize;
        entityHeight = 32 * scaledSize;

        solidArea.width = entityWidth/2;
        solidArea.height = entityHeight * 2 / 3;
        solidArea.x = (entityWidth - solidArea.width) / 2;
        solidArea.y = entityHeight - solidArea.height;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        imageSetUp();
        setDialogue();
    }

    public void imageSetUp() {

        BufferedImage[] sprits = SpriteStorage.OLD_MAN_WALK;

        int pointer = 0;

        animations = new EnumMap<>(EntityDirection.class);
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
                DOWN,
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
    }

    public void setDialogue() {

        dialogues[0] = "Hello, Boy.";
        dialogues[1] = "So you have come to this island to find the \ntreasure.";
        dialogues[2] = "I used to be a great wizard but now... \nI'm a bit too old for taking an advanture.";
        dialogues[3] = "Well, good luck on you.";
    }

    // AI FOR OLD MAN MOVEMENTS
    public void setAction() {

        if(onPath) {
            followPath();
        }
        else {
            actionLockCounter++;
            if(actionLockCounter == 120) {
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

    public void speak() {
        super.speak();

        onPath = true;
    }
}