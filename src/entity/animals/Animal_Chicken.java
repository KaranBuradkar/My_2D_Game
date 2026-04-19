package src.entity.animals;

import src.entity.object.OBJ_Coin;
import src.strategy.pathFindingStrategy.AstarPathFindingStrategy;
import src.entity.Entity;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.main.GamePanel;
import src.settings.GameTime;
import src.storage.SpriteStorage;
import src.utilz.enums.EntityType;
import src.utilz.enums.GameMap;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.EnumMap;

import static src.utilz.enums.EntityDirection.*;

public class Animal_Chicken extends Animal {

    // AI State
    private enum ChickenState { IDLING, WANDERING, EATING, SLEEPING }
    private ChickenState currentState;

    // Needs (0 to 100)
    private float hunger;
    private float energy;

    // Timers and Targets
    private float stateTimer;

    // --- AI Tuning GameConstant (NEW) ---
    // These values are balanced for a 12-minute day cycle.
    private static final float HUNGER_INCREASE_RATE = 0.25f; // Points per second
    private static final float EATING_HUNGER_DECREASE_RATE = 5.0f;  // Points per second
    private static final float WANDERING_ENERGY_DECREASE_RATE = 0.3f;  // Points per second
    private static final float IDLING_ENERGY_INCREASE_RATE = 1.0f;   // Points per second
    private static final float SLEEPING_HUNGER_INCREASE_RATE = 0.05f; // Slower hunger gain at night
    private static final float HUNGER_THRESHOLD_TO_EAT = 55.0f;
    private static final float ENERGY_THRESHOLD_TO_IDLE = 30.0f;

    public Animal_Chicken(GamePanel gp, int worldX, int worldY, GameMap map) {
        super(gp);

        // --- Basic Setup ---
        type = EntityType.CHICKEN;
        name = "chicken";
        hasShadow = true;
        speed = 2; // A more natural speed
        maxLife = 4;
        life = maxLife;
        this.worldX = worldX;
        this.worldY = worldY;

        setAnyDirection();

        // --- Initial State ---
        // Start with some random needs to make chickens feel different
        this.hunger = getRandomValue(10, 40);
        this.energy = getRandomValue(50, 100);
        currentState = ChickenState.WANDERING; // Start by wandering
        stateTimer = getRandomTime(5, 10);

        setPathFindingStrategy(new AstarPathFindingStrategy(gp, this, map));
        setWanderStrategy(null);

        // --- Other Setup ---
        entityWidth = 32;
        entityHeight = 32;
        solidArea.x = 8 * GameConstant.SCALE;
        solidArea.y = 6 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 11 * GameConstant.SCALE;
        solidArea.height = 8 * GameConstant.SCALE;
        getImages();
    }

    // This is the main update loop called from GamePanel
    @Override
    public void update() {
        manageSpriteCounter();
        // *** CRITICAL FIX: Replaced the hardcoded 0.6f with a proper deltaTime ***
        final float DELTA_TIME = 1.0f / 60.0f; // Assuming 60 FPS
        updateAI(DELTA_TIME, gp.getGameTime());
        handleInvincible();
    }

    private void updateAI(float deltaTime, GameTime gameTime) {
        // Always update hunger
        hunger += (currentState == ChickenState.SLEEPING ? SLEEPING_HUNGER_INCREASE_RATE : HUNGER_INCREASE_RATE) * deltaTime;
        hunger = Math.max(0, Math.min(100, hunger));

        // State machine logic
        stateTimer -= deltaTime;
        switch (currentState) {
            case IDLING:
                energy += IDLING_ENERGY_INCREASE_RATE * deltaTime;
                energy = Math.min(100, energy);
                if (energy >= 70) {
                    if (stateTimer <= 0) {
                        chooseNextState(gameTime);
                    }
                }
                break;

            case WANDERING:
                wandering();
                energy -= WANDERING_ENERGY_DECREASE_RATE * deltaTime;
                energy = Math.max(0, energy);
                if (stateTimer <= 0 || !onPath) {
                    onPath = false;
                    chooseNextState(gameTime);
                }
                break;

            case EATING:
                hunger -= EATING_HUNGER_DECREASE_RATE * deltaTime;
                if (hunger < 30) {
                    if (stateTimer <= 0) {
                        // Finished this eating session, decide what to do next
                        chooseNextState(gameTime);
                    }
                }
                break;

            case SLEEPING:
                // Stay in this state until it's no longer night
                if (!gameTime.isNight()) {
                    energy = 100; // Wake up fully rested
                    chooseNextState(gameTime);
                }
                break;
        }
    }

    private void chooseNextState(GameTime gameTime) {
        // Priority 1: Time of Day -> Sleep
        if (gameTime.isNight()) {
            currentState = ChickenState.SLEEPING;
            onPath = false; // Stop moving
            stateTimer = getRandomTime(5, 10);
            return; // Don't evaluate other states while sleeping
        }

        // Priority 2: Critical Needs -> Eat or Rest
        if (hunger > HUNGER_THRESHOLD_TO_EAT) {
            currentState = ChickenState.EATING;
            stateTimer = getRandomTime(6, 10); // Eat for 6-10 seconds
            onPath = false;
            return;
        }
        if (energy < ENERGY_THRESHOLD_TO_IDLE) {
            if (currentState != ChickenState.IDLING) {
                currentState = ChickenState.IDLING;
                stateTimer = getRandomTime(3, 5); // Rest for 5-8 seconds
                onPath = false;
            }
            return;
        }

        // Priority 3: Normal Behavior -> Wander
        currentState = ChickenState.WANDERING;
        stateTimer = getRandomTime(15, 30); // Wander for a bit
        setNewRandomTarget();
    }

    // --- Helper and Movement Methods ---

    private void wandering() {
        // The navigator updates the direction when needed.
        // This method just handles the movement.
        pathFinder.followPath();

        checkCollision();

        if (!collisionOn) {
            switch (direction) {
                case UP: worldY -= speed; break;
                case DOWN: worldY += speed; break;
                case LEFT: worldX -= speed; break;
                case RIGHT: worldX += speed; break;
                default: break;
            }
        } else {
            // If stuck, give up on this path and choose a new state.
            onPath = false;
        }
    }

    private void setNewRandomTarget() {
        int currentTileX = worldX / GameConstant.TILE_SIZE;
        int currentTileY = worldY / GameConstant.TILE_SIZE;
        int xOffset, yOffset;
        do {
            xOffset = gp.random.nextInt(11) - 5;
            yOffset = gp.random.nextInt(11) - 5;
        } while (xOffset == 0 && yOffset == 0);

        goalCol = currentTileX + xOffset;
        goalRow = currentTileY + yOffset;
        goalCol = Math.max(0, Math.min(gp.worldMap.getMaxCol(gp.currentMap()) - 1, goalCol));
        goalRow = Math.max(0, Math.min(gp.worldMap.getMaxRow(gp.currentMap()) - 1, goalRow));

        onPath = true;
        pathFinder.searchPath(this, goalCol, goalRow); // The path is calculated here.

        // *** ADD THIS BLOCK TO SET THE INITIAL DIRECTION ***
        // After calculating the path, set the direction to the first node.
        if (!pathFinder.getPath().isEmpty()) {
            int firstNodeCol = pathFinder.getPath().getFirst().col;
            int firstNodeRow = pathFinder.getPath().getFirst().row;

            // Determine direction to the VERY FIRST step of the path
            if (currentTileX < firstNodeCol) {
                direction = RIGHT;
            } else if (currentTileX > firstNodeCol) {
                direction = LEFT;
            } else if (currentTileY < firstNodeRow) {
                direction = DOWN;
            } else if (currentTileY > firstNodeRow) {
                direction = UP;
            }
        } else {
            // If no path was found, immediately give up.
            onPath = false;
        }
    }

    protected void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {
        int y = screenY + entityHeight;

        BufferedImage shadow = switch (direction) {
            case UP -> shadowSprite[0];
            case LEFT -> shadowSprite[1];
            case DOWN -> shadowSprite[2];
            default -> shadowSprite[3];
        };

        g2.drawImage(shadow, screenX, screenY, null);
    }

    private float getRandomTime(int min, int max) {
        return gp.random.nextFloat(min, max);
    }

    private float getRandomValue(int min, int max) {
        return min + (float) Math.random() * (max - min);
    }

    // --- Graphics and Drawing Methods (largely unchanged) ---

    @Override
    protected BufferedImage spriteSelection() {
        // Select sprite based on state and direction
        return switch (currentState) {
            case IDLING -> animations.get(direction)[0]; // Idle images

            case SLEEPING -> switch (direction) {
                case UP -> eatingSprite[0][2];
                case LEFT -> eatingSprite[1][2];
                case DOWN -> eatingSprite[2][2];
                default -> eatingSprite[3][2];
            };

            case WANDERING -> super.spriteSelection(); // Use default walking animation

            case EATING -> switch (direction) {
                case UP -> eatingSprite[0][spriteNum - 1];
                case LEFT -> eatingSprite[1][spriteNum - 1];
                case DOWN -> eatingSprite[2][spriteNum - 1];
                default -> eatingSprite[3][spriteNum - 1];
            };
        };
    }

    // Getters for images, draw debug, etc. remain the same...
    public void getImages() {
        BufferedImage[] sprits = SpriteStorage.CHICKEN_WALK;
        int pointer = 0;

        animations = new EnumMap<>(EntityDirection.class);
        assert sprits != null;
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

        sprits = SpriteStorage.CHICKEN_EAT;
        pointer = 0;
        for (int j = 0; j < eatingSprite.length; j++) {
            for (int i = 0; i < eatingSprite[0].length; i++) {
                assert sprits != null;
                if (pointer < sprits.length && sprits[pointer] != null) eatingSprite[j][i] = sprits[pointer++];
            }
        }
        sprits = SpriteStorage.CHICKEN_WALK_SHADOW;
        pointer = 0;
        for (int i = 0; i < shadowSprite.length; i++) {
            assert sprits != null;
            if (pointer < sprits.length && sprits[pointer] != null) shadowSprite[i] = sprits[pointer++];
        }
    }

    @Override
    public Entity getDrop() {
        return new OBJ_Coin(gp, worldX + entityWidth/2, worldY + entityHeight/2);
    }

    protected void drawDebug(Graphics2D g2, int X, int Y) {
        super.drawDebug(g2, X, Y);
        int x = X + entityWidth;
        int y = Y;
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString(currentState.toString(), x, y); y += 20;
        g2.drawString(String.format("Timer: %.1f", stateTimer), x, y); y += 20;
        g2.setColor(Color.GREEN);
        g2.drawString(String.format("Energy: %.1f", energy), x, y); y += 20;
        g2.setColor(Color.ORANGE);
        g2.drawString(String.format("Hunger: %.1f", hunger), x, y); y += 20;

        // 1. Get the target's absolute position in the game world
        int targetWorldX = goalCol * GameConstant.TILE_SIZE;
        int targetWorldY = goalRow * GameConstant.TILE_SIZE;

        // 2. Calculate its position relative to the player's camera
        int targetScreenX = targetWorldX - gp.player.getWorldX() + gp.player.screenX;
        int targetScreenY = targetWorldY - gp.player.getWorldY() + gp.player.screenY;

        // 3. Draw the oval using the calculated SCREEN coordinates
        g2.setColor(Color.red);
        g2.fillOval(targetScreenX, targetScreenY, GameConstant.TILE_SIZE, GameConstant.TILE_SIZE);
    }
}