package src.entity;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.Objects;

import src.system.SoundManager;
import src.strategy.pathFindingStrategy.Node;
import src.strategy.pathFindingStrategy.PathFindingStrategy;
import src.strategy.wanderStrategy.WanderStrategy;
import src.main.GamePanel;
import src.utilz.UtilityTool;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.EntityType;

import static src.utilz.GameConstant.TILE_SIZE;
import static src.utilz.enums.EntityDirection.*;

public abstract class Entity extends AbstractEntity {

    public boolean collision;
    public int scaledSize = 1;
    protected int animationSpeed = 10;

    // BEHAVIOUR
    protected PathFindingStrategy pathFinder;
    // The "brain" for wandering wanderStrategy
    protected WanderStrategy wanderStrategy;

    // IMAGES
    protected Map<EntityDirection, BufferedImage[]> animations;
    protected Map<EntityDirection, BufferedImage[]> spriteShadow;
    public BufferedImage[] dyingSprite;
    protected final BufferedImage[] shadowSprite = new BufferedImage[4];
    protected final BufferedImage[][] eatingSprite = new BufferedImage[4][4];
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2,
            attackLeft1, attackLeft2, attackRight1, attackRight2;

    // DIALOGUES
    int dialogueIndex = 0;
    public String[] dialogues = new String[20];

    protected int goalCol;
    protected int goalRow;

    // STATES
    public EntityDirection knockbackDirection;
    public EntityDirection direction;
    public int spriteNum = 1;
    public boolean collisionOn = false;
    public boolean invincible = false;
    public boolean attacking = false;
    public boolean damaging = false;
    public boolean alive = true;
    public boolean dying = false;
    public boolean hpBarOn = false;
    public boolean onPath = false;
    public boolean hasShadow = false;
    public boolean hasBoost = false;
    public boolean canJump = false;
    public boolean knockBack = false;

    public int spriteCounter = 0;
    public int actionLockCounter = 0;
    public int invincibleCounter = 0;
    public int shootAvailableCounter = 0;
    public int dyingCounter = 0;
    public int hpBarCounter = 0;
    public int boostCounter = 0;
    public int knockBackCounter = 0;

    // CHARACTER ATTRIBUTE
    public EntityType type;
    public int speed = 0;
    public int digonalSpeed = 0;
    public int defaultSpeed;
    public String name = "";
    public int maxLife = 0;
    public int life= 0;
    public int maxMana;
    public int mana;
    public int level= 0;
    public int strength= 0;
    public int dexterity= 0;
    public int attack= 0;
    public int defense= 0;
    public int exp = 0;
    public int nextLevelExp = 0;
    public int coin = 0;
    protected int itemCount = 0;
    public Entity currentWeapon;
    public Entity currentShield;
    public Projectile projectile;
    protected static final UtilityTool uTool = UtilityTool.instance();

    // ITEM ATTRIBUTES
    public int attackValue;
    public int knockBackPower = 1;
    public int userKnockBackPower = 0;
    public int defenseValue;
    public String description = "item";
    public int useCost;
    public int lightRadius;

    public Entity(GamePanel gp) {
        super(gp);
        setAnyDirection();
    }

    public Entity(GamePanel gp, int worldCol, int worldRow) {
        this(gp);
        this.worldX = worldCol * TILE_SIZE;
        this.worldY = worldRow * TILE_SIZE;
    }

    public void checkCollision() {
        collisionOn = false;
        gp.cChecker.checkTile(this);
//        int objectIndex = gp.cChecker.checkObject(this, collision);
        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
        int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
        int buildIndex = gp.cChecker.checkEntity(this, gp.build);
        int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
        int objIndex = gp.cChecker.checkEntity(this, gp.obj);
        gp.cChecker.checkInteractiveTile(this, gp.iTile);
        boolean contactPlayer = gp.cChecker.checkPlayer(this);

        if (this.type == EntityType.MONSTER) {
            if (npcIndex != 999 || monsterIndex != 999 || animalIndex != 999) {
                this.direction = IDEAL;
            }
            if (objIndex != 999 || buildIndex != 999) {
                direction = oppositeDirection(direction);
            }
        }

        if(this.type == EntityType.MONSTER && contactPlayer) {
            damagePlayer(this.attack, this.knockBackPower);
        }

        // ANIMAL BOOST
        if(this.type == EntityType.ANIMAL) {
            if(contactPlayer) {
                hasBoost = true;
            }
            if(hasBoost) {
                animationSpeed = 4;
                speed = 3;
                boostCounter++;
                if(boostCounter >= 120) {
                    speed = 1;
                    animationSpeed = 12;
                    hasBoost = false;
                    boostCounter = 0;
                }
            }
        }
    }

    public void update() {

        // If knock back is on
        if(knockBack) this.knockBackLogic();
        // Regular Logic
        else this.updateAI();

        // sprite change on each 12 frame
        manageSpriteCounter();

        // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
        handleInvincible();
    }

    // This is your main updateAI. It should NOT be overridden.
    // You might want to rename it to something like 'runAIFrame()'
    protected void updateAI() {

        // 1. "Think": Let the subclass decide what to do (e.g., set direction)
        setAction();

        // 2. "React": Check for collisions based on that decision
        checkCollision();

        // 3. "Act": Perform the movement
        if (collisionOn) {
            // Simple reaction: pick a new direction
            setAnyDirection();
        }
        // IF COLLISION IS FALSE, PLAYER CAN MOVE
        else {
            switch (direction) {
                case UP: worldY -= speed; break;
                case DOWN: worldY += speed; break;
                case LEFT: worldX -= speed; break;
                case RIGHT: worldX += speed; break;
            }
        }
    }

    /**
     * The "Brain" of the entity. Subclasses (like monsters and NPCs)
     * MUST override this method to implement their specific logic.
     */
    protected void setAction() {
        // Default behavior for a "dumb" entity:
        // Stand still, or pick a random direction every 2 seconds.
        actionLockCounter++;
        if(actionLockCounter > 120) {
            setAnyDirection();
            actionLockCounter = 0;
        }
    }

    protected void knockBackLogic() {
        EntityDirection original = direction;
        direction = knockbackDirection;
        checkCollision();

        knockBackCounter++;
        if(knockBackCounter >= 2 || collisionOn) {
            knockBackCounter = 0;
            knockBack = false;
            speed = defaultSpeed;
        }
        else {
            // IF COLLISION IS FALSE, PLAYER CAN MOVE
            switch (direction) {
                case UP: worldY -= speed; break;
                case DOWN: worldY += speed; break;
                case LEFT: worldX -= speed; break;
                case RIGHT: worldX += speed; break;
            }
        }
        direction = original;
    }

    protected void handleInvincible() {
        // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
        if(invincible) {
            invincibleCounter++;
            if(invincibleCounter > 10) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    protected void manageSpriteCounter() {
        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > animationSpeed) {
            spriteCounter = 0;

            if(!dying) {
                if(spriteNum < 4) {
                    spriteNum++;
                } else if(spriteNum == 4) {
                    spriteNum = 1;
                }
            }
        }
    }

    public void draw(Graphics2D g2) {

        // Pre-validation sprint present in the screen window
        if (!presentInScreen()) return;

        // get Screen Coordinates
        final int screenX = worldX - gp.player.worldX + gp.player.screenX;
        final int screenY = worldY - gp.player.worldY + gp.player.screenY;

        // Sprite Selection
        BufferedImage image = spriteSelection();

        // Dying Animation
        if(dying) {
            image = this.handleDyingAnimation(g2);
        }

        // DRAW ENTITY
        if (image == null) image = animations.get(DOWN)[0]; // Avoid rest condition
        if(this.invincible) {
            setAlphaValue(g2, 0.5f);
        }

        // Has shadow
        if(this.hasShadow) {
            this.drawShadow(g2, screenX, screenY, this.solidArea.width);
        }

        // Draw jump sprite
        assert image != null;
        if (canJump) this.drawJumpSprite(g2, image, screenX, screenY);
        // Draw Normal Sprite
        else g2.drawImage(image, screenX, screenY, null);

        // RESET ALPHA
        setAlphaValue(g2, 1f);

        // HP BAR DRAW
        if(hpBarOn) this.showHealthBar(g2, screenX, screenY);

        // DEBUG
        if (gp.isDebugOn()) {
            this.drawDebug(g2, screenX, screenY);
        }
    }

    private boolean presentInScreen() {
        return worldX + entityWidth > gp.player.worldX - gp.player.screenX
                && worldX - TILE_SIZE < gp.player.worldX + gp.player.screenX
                && worldY + entityHeight > gp.player.worldY - gp.player.screenY
                && worldY - TILE_SIZE < gp.player.worldY + gp.player.screenY;
    }

    private BufferedImage handleDyingAnimation(Graphics2D g2) {
        // sprite change on each 12 frame
        if(dyingSprite != null && dyingSprite[spriteNum] != null) {
            spriteCounter++;
            if(spriteCounter >= 4) {
                spriteCounter = 0;
                spriteNum++;
                if(spriteNum == dyingSprite.length-1) {
                    alive = false;
                }
            }
            return dyingSprite[spriteNum];
        } else alive = false;
        return animations.get(DOWN)[0];
    }

    private void drawJumpSprite(Graphics2D g2, BufferedImage image, int screenX, int screenY) {
        if((!Objects.equals(direction, IDEAL)) && (spriteNum == 2 || spriteNum == 3)) {
            g2.drawImage(image, screenX, screenY - 7, null);
        }
    }

    protected BufferedImage spriteSelection() {
        if (animations == null) return new BufferedImage(TILE_SIZE, TILE_SIZE, Image.SCALE_REPLICATE);
        BufferedImage[] frames = animations.get(direction);

        // Default to 'DOWN' or 'IDEAL' if the current direction has no animation
        if (frames == null) {
            frames = animations.get(DOWN);
        }

        // Use spriteNum (1-4) as an index (0-3)
        int frameIndex = spriteNum - 1;
        if (frameIndex < 0 || frameIndex >= frames.length) {
            frameIndex = 0; // Default to the first frame if out of bounds
        }

        return frames[frameIndex];
    }

    protected void drawDebug(Graphics2D g2, int x, int y) {
        g2.setColor(Color.red);
        g2.drawRect(x+solidArea.x, y + solidArea.y, solidArea.width, solidArea.height);

        if (pathFinder != null) pathFinder.drawPath(g2);
    }

    public void setAnyDirection() {
        switch (gp.random.nextInt(40) / 10) {
            case 0 -> direction = DOWN;
            case 1 -> direction = UP;
            case 2 -> direction = LEFT;
            case 3 -> direction = RIGHT;
        }
    }
    protected void damagePlayer(int attack, int knockBackPower) {
        if (direction.equals(IDEAL)) direction = getEntityDirection();
        if (type != EntityType.PLAYER) gp.player.direction = oppositeDirection(direction);

        knockBack(gp.player, knockBackPower, direction);
        knockBack(this, gp.player.knockBackPower, oppositeDirection(direction));
        if(!gp.player.invincible) {
            if(onPath) onPath = false;
            gp.player.life -= attack;
            gp.player.invincible = true;
            gp.ui.addMessage("Receiving 1 damage!");
            if(gp.player.life < 0) gp.player.life = 0;
        }
    }
    protected void showHealthBar(Graphics2D g2, int screenX, int screenY) {

        if(this.type == EntityType.ANIMAL || this.type == EntityType.MONSTER) {
            double oneScale = (double)TILE_SIZE/maxLife;
            double hpBarValue = oneScale*life;

            g2.setColor(new Color(35, 35, 35));
            g2.fillRect(screenX-1, screenY-16, TILE_SIZE+2, 12);
            g2.setColor(new Color(225, 0, 30));
            g2.fillRect(screenX, screenY-15, (int)hpBarValue, 10);

            hpBarCounter++;

            if(hpBarCounter > 300) {
                hpBarCounter = 0;
                hpBarOn = false;
            }

            if(invincible) {
                hpBarOn = true;
                setAlphaValue(g2, 0.4f);
            }
        }
    }

    protected void followPath() {
        if (pathFinder == null || this.pathFinder.getPath().isEmpty()) {
            onPath = false;
            return;
        }

        // 1. GET THE CURRENT TARGET NODE
        Node nextNode = this.pathFinder.getPath().getFirst();
        int targetCol = nextNode.col;
        int targetRow = nextNode.row;

        // 2. CHECK IF WE HAVE REACHED THE NODE
        int currentCol = (worldX + solidArea.x + solidArea.width / 2) / TILE_SIZE;
        int currentRow = (worldY + solidArea.y + solidArea.height / 2) / TILE_SIZE;

        if (currentCol == targetCol && currentRow == targetRow) {
            // We reached the node, so remove it from the path.
            this.pathFinder.getPath().removeFirst();

            // 3. IF THE PATH IS NOT FINISHED, SET THE DIRECTION FOR THE *NEXT* NODE
            if (!this.pathFinder.getPath().isEmpty()) {
                Node newNextNode = this.pathFinder.getPath().getFirst();
                int newTargetCol = newNextNode.col;
                int newTargetRow = newNextNode.row;

                // Determine direction to the NEW target and store it.
                // This now only happens ONCE per world.
                if (currentCol < newTargetCol) direction = RIGHT;
                else if (currentCol > newTargetCol) direction = LEFT;
                else if (currentRow < newTargetRow) direction = DOWN;
                else if (currentRow > newTargetRow) direction = UP;

            } else {
                // 4. PATH IS COMPLETE
                onPath = false;
            }
        }
    }

    protected void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {

        if(type != EntityType.PLAYER) {
            screenX = screenX + this.solidArea.x;
            if(canJump && !Objects.equals(direction, IDEAL) && (spriteNum == 2 || spriteNum == 3)) { screenX += 5; shadowWidth -= 10;}
            screenY = screenY + entityHeight - 7;
        }

        g2.setColor(Color.black);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        g2.fillOval(screenX, screenY, shadowWidth, 10);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

    }

    public void speak() {
        if(dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
        }
        gp.ui.addCurrentDialogue(dialogues[dialogueIndex]);
        dialogueIndex++;

        switch (gp.player.direction) {
            case UP: direction = DOWN; break;
            case DOWN: direction = UP; break;
            case LEFT: direction = RIGHT; break;
            case RIGHT: direction = LEFT; break;
        }
    }

    // ITEM COUNT MODIFICATIONS
    public void increment() {itemCount++;}
    public void decrement(){itemCount--;}
    public int getCount(){ return itemCount;}

    // PARTICLE ATTRIBUTES
    public void generateParticle(Entity generator, Entity target) {
        Color color = generator.getParticleColor();
        int size = generator.getParticleSize();
        int speed = generator.getParticleSpeed();
        int maxLife = generator.getParticleMaxLife();

        Particle p1 = new Particle(gp, target, color, size, speed, maxLife, 1, -1);
        gp.addEntity(gp.currentMap(), p1, EntityType.PARTICLE);
        p1 = new Particle(gp, target, color, size, speed, maxLife, 1, 1);
        gp.addEntity(gp.currentMap(), p1, EntityType.PARTICLE);
        p1 = new Particle(gp, target, color, size, speed, maxLife, -1, -1);
        gp.addEntity(gp.currentMap(), p1, EntityType.PARTICLE);
        p1 = new Particle(gp, target, color, size, speed, maxLife, -1, 1);
        gp.addEntity(gp.currentMap(), p1, EntityType.PARTICLE);
    }

    protected void knockBack(Entity entity, int knockbackPower, EntityDirection knockbackDirection) {
        entity.knockbackDirection = knockbackDirection;
        entity.speed = knockbackPower;
        entity.knockBack = true;
        gp.playSE(SoundManager.knockback);

    }

    protected EntityDirection getEntityDirection() {
        Rectangle playerP = gp.player.getAbsoluteSolidPosition();
        int playerCol = playerP.x + playerP.width/2;
        int playerRow = playerP.y + playerP.height/2;

        int entityCenterX = (worldX + solidArea.x + solidArea.width/2);
        int entityCenterY = (worldY + solidArea.y + solidArea.height/2);

        // 2. Calculate the difference
        int dCol = playerCol - entityCenterX;
        int dRow = playerRow - entityCenterY;

        // 3. Determine the primary axis of attack (up/down or left/right)
        EntityDirection projectileDirection;
        if (Math.abs(dCol) > Math.abs(dRow)) {
            projectileDirection = (dCol > 0) ? RIGHT : LEFT;
        } else {
            projectileDirection = (dRow > 0) ? DOWN : UP;
        }
        return projectileDirection;
    }

    @Override
    protected void damageReaction(int damage) {
        this.life -= damage;
        this.onPath = true;
        this.invincible = true;
        this.hpBarOn = true;
        actionLockCounter = 0;
    }

    /**
     * Assigns a wandering wanderStrategy to this entity.
     * @param strategy The wandering algorithm to use.
     */
    public void setWanderStrategy(WanderStrategy strategy) {
        this.wanderStrategy = strategy;
    }

    /**
     * Assigns a path finding wanderStrategy to this entity.
     * @param strategy The path finding algorithm to use.
     */
    public void setPathFindingStrategy(PathFindingStrategy strategy) {
        this.pathFinder = strategy;
    }

    public Image getImage() {
        return animations.get(DOWN)[0];
    }

    protected void moveToNextStep() {
        // --- MOVEMENT LOGIC NOW LIVES HERE ---
        collisionOn = false;
        checkCollision();

        if (!collisionOn) {
            switch (direction) {
                case UP: worldY -= speed; break;
                case DOWN: worldY += speed; break;
                case LEFT: worldX -= speed; break;
                case RIGHT: worldX += speed; break;
            }
        }
    }
}