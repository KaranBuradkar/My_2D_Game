package src.entity.monster;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import src.strategy.pathFindingStrategy.AstarPathFindingStrategy;
import src.storage.SpriteStorage;
import src.strategy.wanderStrategy.KnightWanderStrategy;
import src.entity.Entity;
import src.entity.Projectile;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.GameMap;
import src.utilz.enums.SlimeStates;
import src.main.GamePanel;
import src.entity.object.OBJ_Coin;
import src.entity.object.OBJ_Rock;
import src.entity.object.OBJ_Shield_Normal;
import src.entity.object.OBJ_SlimeBall;
import src.utilz.enums.EntityType;

import static src.utilz.enums.EntityDirection.*;
import static src.utilz.enums.SlimeStates.ATTACKING;
import static src.utilz.enums.SlimeStates.CHASING;

public class MON_RedSlime extends Entity {

    // AI State and Counters
    private SlimeStates currentState;
    private int actionLockCounter = 0;
    private int pathSearchCounter = 0;
    private int attackCounter = 0;

    private int lastTargetCol;
    private int lastTargetRow;

    // AI Configuration
    private static final int AGGRO_RADIUS = 10; // Will notice the player from 7 tiles away
    private static final int ATTACK_RADIUS = 3;  // Will start attacking from 4 tiles away

    public MON_RedSlime(GamePanel gp, int worldX, int worldY, GameMap map) {
        super(gp);

        // Basic Monster Setup
        type = EntityType.MONSTER;
        name = "Red Slime";
        defaultSpeed = 2; // Slower speed is better for this type of AI
        speed = defaultSpeed;
        maxLife = 10;
        life = maxLife;
        attack = 2;
        exp = 4;
        hasShadow = true;
        alive = true;
        knockBackPower = 4;
        projectile = new OBJ_Rock(gp, 0, 0);

        // Solid Area Setup
        scaledSize = 3;
        solidArea.x = 3 * scaledSize;
        solidArea.y = 7 * scaledSize;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 10 * scaledSize;
        solidArea.height = 8 * scaledSize;

        // Initial AI State
        currentState = SlimeStates.WANDERING;
        setWanderStrategy(new KnightWanderStrategy());
        setPathFindingStrategy(new AstarPathFindingStrategy(gp, this, map));

        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        // Set position and get images
        this.worldX = worldX;
        this.worldY = worldY;
        spriteSetUp();
    }

    protected void spriteSetUp() {

        animations = new EnumMap<>(EntityDirection.class);
        BufferedImage[] sprites = SpriteStorage.RED_SLIME;
        EntityDirection[] dir = {UP, LEFT, DOWN, RIGHT};
        loadAnimation(sprites, animations, dir);

        dyingSprite = new BufferedImage[7];
        for(int i=0; i < dyingSprite.length; i++) {
            dyingSprite[i] = uTool.setUp("/res/monster/slime/miniRedSlime/redSlimeDying00" +i, entityWidth, entityHeight);
        }
    }

    public void update() {

        if(knockBack) {
            super.knockBackLogic();
            return;
        }

        // The AI Brain makes decisions and sets the direction
        updateAI();

        // sprite change on each 12 frame
        manageSpriteCounter();

        // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
        handleInvincible();
    }

    private void attack() {
        onPath = false; // Stop pathfinding to stand still and attack
        direction = getEntityDirection();
//        direction = IDEAL;

        attackCounter++;
        // Attack once every 1.5 seconds (90 frames)
        if (attackCounter > 90) {

            // Create a new projectile for the attack
            Projectile currentProjectile = new OBJ_Rock(gp);

            // 1. Get projectile direction (your logic for this is correct)
            EntityDirection projectileDirection = direction;

            // 2. Get the CENTER pixel coordinates for both player and monster
            int playerCenterX = gp.player.getWorldX() + gp.player.solidArea.x + (gp.player.solidArea.width / 2);
            int playerCenterY = gp.player.getWorldY() + gp.player.solidArea.y + (gp.player.solidArea.height / 2);

            int monsterCenterX = worldX + solidArea.x + (solidArea.width / 2);
            int monsterCenterY = worldY + solidArea.y + (solidArea.height / 2);

            int projectileStartX, projectileStartY;
            projectileStartX = monsterCenterX - currentProjectile.getEntityWidth()/2;
            projectileStartY = monsterCenterY - currentProjectile.getEntityHeight()/2;

            // 4. Set the projectile
            currentProjectile.set(projectileStartX, projectileStartY, projectileDirection,
                    true, this.projectile.maxLife, this, 1, 1);

            // 5. Add the projectile to the game world
            gp.getCurrentMapProjectiles().add(currentProjectile);
            knockBack(this, currentProjectile.userKnockBackPower, oppositeDirection(currentProjectile.direction));
            log.debug("Slime attacks!");

            attackCounter = 0; // Reset cooldown
        }
    }

    private void chase(int playerCol, int playerRow) {
        if (direction.equals(IDEAL)) setAnyDirection();

        onPath = true;
        pathSearchCounter++;
        // Recalculate path to player once per second to save performance
        if (pathSearchCounter > 60) {
            goalCol = playerCol;
            goalRow = playerRow;
            pathFinder.searchPath(this, goalCol, goalRow);
            pathSearchCounter = 0;
        }
//        pathFinder.searchPath(this, goalCol, goalRow);
        pathFinder.followPath();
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
        pathFinder.followPath();
//        super.followPath();
    }

    protected void updateAI() {

        // === 1. GET DISTANCE TO PLAYER ===
        int playerCol = (gp.player.getWorldX() + gp.player.solidArea.x + gp.player.solidArea.width/2) / gp.tileSize;
        int playerRow = (gp.player.getWorldY() + gp.player.solidArea.y + gp.player.solidArea.height/2) / gp.tileSize;

        int monsterCol = (worldX + solidArea.x + solidArea.width/2) / gp.tileSize;
        int monsterRow = (worldY + solidArea.y + solidArea.height/2) / gp.tileSize;
        int distance = Math.abs(playerCol - monsterCol) + Math.abs(playerRow - monsterRow);

        // === 2. STATE TRANSITION LOGIC ===
        // This is the core of the FSM. It decides what state to be in.
        if (distance <= ATTACK_RADIUS && isAligned()) {
            currentState = SlimeStates.ATTACKING;
        } else if (distance <= AGGRO_RADIUS) {
            currentState = CHASING;
        } else {
            currentState = SlimeStates.WANDERING;
        }

        // === 3. STATE ACTION LOGIC ===
        // Execute the wanderStrategy for the current state.
        switch (currentState) {
            case WANDERING -> wander();
            case CHASING -> chase(playerCol, playerRow);
            case ATTACKING -> attack();
        }

        if (currentState != ATTACKING) {
            super.moveToNextStep();
        }
    }

    @Override
    protected void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {}

    private boolean isAligned() {

        Rectangle playerPosition = gp.player.getAbsoluteSolidPosition();

        int playerSolidLeftX = playerPosition.x;
        int playerSolidRightX = playerPosition.x + playerPosition.width;

        int playerSolidTopY = playerPosition.y;
        int playerSolidBottomY = playerPosition.y + playerPosition.height;

        int monsterSolidCenterX = worldX + solidArea.x + solidArea.width/2;

        int monsterSolidCenterY = worldY + solidArea.y + solidArea.height/2;

        boolean isXAligned = playerSolidLeftX < monsterSolidCenterX && monsterSolidCenterX < playerSolidRightX;
        boolean isYAligned = playerSolidTopY < monsterSolidCenterY && monsterSolidCenterY < playerSolidBottomY;

        return isXAligned || isYAligned;
    }

    public Entity getDrop(){
        new OBJ_SlimeBall(gp);
        Entity entity;

        int probability = gp.random.nextInt(100)+1;
        if(probability < 50) {
            entity = new OBJ_Coin(gp);
        }
        else if(probability < 80) {
            entity = new OBJ_Coin(gp);
        }
        else if(probability < 100) {
            entity = new OBJ_Shield_Normal(gp);
        }
        else {
            entity = new OBJ_SlimeBall(gp);
        }

        entity.setWorldX(worldX + this.entityWidth / 2 - entity.getEntityWidth() / 2);
        entity.setWorldY(worldY + this.entityHeight / 2 - entity.getEntityHeight() / 2);
        entity.alive = true;

        return entity;
    }

    @Override
    protected void drawDebug(Graphics2D g2, int screenX, int screenY) {
        // 1. Draw the default debug info from the parent Entity class (e.g., collision box)
        super.drawDebug(g2, screenX, screenY);

        int gx = goalCol * gp.tileSize - gp.player.getWorldX() + gp.player.screenX;
        int gy = goalRow * gp.tileSize - gp.player.getWorldY() + gp.player.screenY;

        g2.setColor(Color.green);
        g2.fillOval(gx, gy, gp.tileSize, gp.tileSize);

        g2.setColor(Color.BLACK);

        int playerCol = (gp.player.getWorldX() + gp.player.solidArea.x + gp.player.solidArea.width/2) / gp.tileSize;
        int playerRow = (gp.player.getWorldY() + gp.player.solidArea.y + gp.player.solidArea.height/2) / gp.tileSize;
        int monsterCol = (worldX + solidArea.x + solidArea.width/2) / gp.tileSize;
        int monsterRow = (worldY + solidArea.y + solidArea.height/2) / gp.tileSize;

        int extraY = 0;
        g2.drawString(currentState.toString(), screenX+entityWidth, screenY+extraY); extraY += gp.tileSize/2;
        g2.drawString("col: "+monsterCol+" row: "+monsterRow, screenX+entityWidth, screenY+extraY); extraY += gp.tileSize/2;
        g2.drawString("pCol: "+playerCol+" pRow: "+playerRow, screenX+entityWidth, screenY+extraY); extraY += gp.tileSize/2;
        g2.drawString("onPath: "+onPath, screenX+entityWidth, screenY+extraY);

        // 2. Visualize the AI's calculated path
//        g2.setColor(new Color(255, 0, 255, 70)); // Translucent pink for the path
//        List<Node> path = pathFinder.getPath();
//        for (Node n : path) {
//            int pathScreenX = n.col * gp.tileSize - gp.player.worldX + gp.player.screenX;
//            int pathScreenY = n.row * gp.tileSize - gp.player.worldY + gp.player.screenY;
//            g2.fillRect(pathScreenX, pathScreenY, gp.tileSize, gp.tileSize);
//        }

        // 3. Visualize the AI's detection ranges
        int centerX = screenX + entityWidth / 2;
        int centerY = screenY + entityHeight / 2;
        Stroke oldStroke = g2.getStroke();
        g2.setStroke(new BasicStroke(2)); // Make the range outlines thicker

        // Draw Chasing Range (AGGRO_RADIUS)
        g2.setColor(Color.YELLOW);
        int aggroSide = AGGRO_RADIUS * 2 * gp.tileSize;
        g2.drawRect(centerX - aggroSide / 2, centerY - aggroSide / 2, aggroSide, aggroSide);

        int dx = Math.abs(gp.player.getWorldX() - worldX);
        int dy = Math.abs(gp.player.getWorldY() - worldY);
        int dis = Math.max(dx, dy);
        if (aggroSide/2 > dis) {
            g2.setColor(new Color(255, 0, 255, 70));
            g2.fillRect(centerX - aggroSide/2, centerY - aggroSide/2, aggroSide, aggroSide);
        }

        // Draw Attack Range (ATTACK_RADIUS)
        g2.setColor(Color.RED);
        int attackSide = ATTACK_RADIUS * 2 * gp.tileSize;
        g2.drawRect(centerX - attackSide / 2, centerY - attackSide / 2, attackSide, attackSide);

        // Restore the original graphics settings
        g2.setStroke(oldStroke);
    }
}
