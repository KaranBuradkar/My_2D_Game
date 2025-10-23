package src.entity.monster;

import src.pathFindingStrategy.AstarPathFindingStrategy;
import src.wanderStrategy.KnightWanderStrategy;
import src.entity.Entity;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.EntityType;
import src.utilz.enums.SlimeStates;
import src.main.GamePanel;
import src.entity.object.OBJ_Coin;
import src.entity.object.OBJ_SlimeBall;
import src.storage.SpriteStorage;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;
import static src.utilz.enums.EntityDirection.RIGHT;
import static src.utilz.enums.EntityDirection.UP;
import static src.utilz.enums.SlimeStates.WANDERING;

public class MON_BlueBabySlime extends Entity {

    private final SlimeStates currentState;

    public MON_BlueBabySlime(GamePanel gp, int worldX, int worldY) {
        super(gp);

        // Basic Monster Setup
        type = EntityType.MONSTER;
        name = "Blue Baby Slime";
        defaultSpeed = 1; // Slower speed is better for this type of AI
        speed = defaultSpeed;
        maxLife = 10;
        life = maxLife;
        attack = 2;
        exp = 4;
        hasShadow = true;
        alive = true;
        knockBackPower = 4;

        // Solid Area Setup
        scaledSize = 3;
        solidArea.x = 3 * scaledSize;
        solidArea.y = 7 * scaledSize;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 10 * scaledSize;
        solidArea.height = 8 * scaledSize;

        // Initial AI State
        currentState = WANDERING;
        setWanderStrategy(new KnightWanderStrategy());
        setPathFindingStrategy(new AstarPathFindingStrategy(gp, this));

        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        // Set position and get images
        this.worldX = worldX;
        this.worldY = worldY;
        spriteSetUp();
    }

    @Override
    protected void spriteSetUp() {
        super.spriteSetUp();

        animations = new EnumMap<>(EntityDirection.class);
        spriteShadow = new EnumMap<>(EntityDirection.class);
        EntityDirection[] dirs = new EntityDirection[]{DOWN, LEFT, RIGHT, UP};

        // Load main sprites
        loadAnimation(SpriteStorage.BLUE_BABY_SLIME, animations, dirs);
        // Load shadow sprites
        loadAnimation(SpriteStorage.BLUE_BABY_SLIME_SHADOW, spriteShadow, dirs);
    }

    protected void setAction() {
        // Execute the wanderStrategy for the current state.
        if (WANDERING.equals(currentState)) {
            wander();
        }
    }

    private void wander() {
        if (direction.equals(IDEAL)) setAnyDirection();

        onPath = true; // Stay onPath to follow the wandering route
        actionLockCounter++;

        // After 2 seconds, find a new random spot to walk to
        if (actionLockCounter > 120) {
            if (wanderStrategy != null) {
                int[] target = wanderStrategy.getNextWanderTarget(gp, getCol(), getRow());
                goalCol = target[0];
                goalRow = target[1];
                pathFinder.searchPath(this, goalCol, goalRow);
            }
            actionLockCounter = 0;
        }

        // This just sets the 'direction' variable.
        pathFinder.followPath();
    }

    @Override
    protected void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {

        int index = spriteNum - 1;
        if (index >= 4 || index <= 0) index = 0;

        // 1. Get the animation array first
        BufferedImage[] shadowAnimation = spriteShadow.get(direction);

        // 2. Check if it's null (e.g., if direction is IDEAL)
        if (shadowAnimation == null || shadowAnimation[index] == null) {
            // If no animation for this direction, use the default draw method
            super.drawShadow(g2, screenX, screenY, shadowWidth);
            return;
        }

        // 3. Now it's safe to get the image from the array
        BufferedImage image = shadowAnimation[index];
        g2.drawImage(image, screenX, screenY, null);
    }

    public Entity getDrop(){
        Entity entity;

        int wx = worldX + this.entityWidth/2;
        int wy = worldY + this.entityHeight/2;
        int probability = gp.random.nextInt(100)+1;
        if(probability < 50) {
            entity = new OBJ_Coin(gp, wx, wy);
        }
        else {
            entity = new OBJ_SlimeBall(gp, wx, wy);
        }

        entity.alive = true;
        return entity;
    }
}
