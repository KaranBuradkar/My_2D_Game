package src.entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.EnumMap;
import java.util.List;

import src.entity.newSystem.InteractiveTile;
import src.resource.paths.SpritePath;
import src.system.SoundManager;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.storage.SpriteStorage;
import src.inputs.KeyHandler;
import src.main.GamePanel;
import src.entity.object.OBJ_Blade;
import src.entity.object.OBJ_Null;
import src.entity.object.OBJ_Shield_Normal;
import src.entity.object.OBJ_Sward_Normal;
import src.utilz.enums.EntityType;
import src.utilz.enums.GameMap;

import static src.utilz.enums.EntityDirection.*;

public class Player extends Entity {

    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public int damageCounter = 0;
    // public ArrayList<Entity> inventory = new ArrayList<>();
    private final Inventory inventory;
    public final int maxInventorySize = 20;

    public Player(GamePanel gp, KeyHandler keyH) {
        super(gp);

        this.keyH = keyH;
        inventory = new Inventory(gp);

        screenX = gp.screenWidth / 2;
        screenY = gp.screenHeight / 2 - (GameConstant.TILE_SIZE / 2);

        // PLAYER SOLID AREA
        solidArea.x = 5 * GameConstant.SCALE;
        solidArea.y = 7 * GameConstant.SCALE;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 7 * GameConstant.SCALE;
        solidArea.height = 7 * GameConstant.SCALE;

        setDefaultValues();
        spriteSetUp();
        setItem();
    }

    private void setDefaultValues() {

        worldX = GameConstant.TILE_SIZE * 30;
        worldY = GameConstant.TILE_SIZE * 31;

        this.entityWidth = GameConstant.TILE_SIZE;
        this.entityHeight = GameConstant.TILE_SIZE;
        attackArea.width = GameConstant.TILE_SIZE;
        attackArea.height = GameConstant.TILE_SIZE;

        defaultSpeed = GameConstant.TILE_SIZE / 6;
        speed = defaultSpeed;

        type = EntityType.PLAYER;
        animationSpeed = 10;

        knockBackPower = 1;

        // PLAYER STATUS
        maxLife = 10;
        life = maxLife;
        level = 1;
        strength = 1;
        dexterity = 0;
        exp = 0;
        nextLevelExp = 6;
        coin = 0;
        maxMana = 4;
        mana = maxMana;
        currentWeapon = new OBJ_Sward_Normal(gp);
        currentShield = new OBJ_Null(gp);
        projectile = new OBJ_Blade(gp);
        attack = getAttack();
        defense = getDefense();
    }

    public void setItem() {
        inventory.addItem(currentWeapon);
    }

    private int getAttack() {
        return attack = strength * currentWeapon.attackValue;
    }

    private int getDefense() {
        return defense = dexterity * currentShield.defenseValue;
    }

    @Override
    protected void spriteSetUp() {

        animations = new EnumMap<>(EntityDirection.class);
        // Load main sprites
        loadAnimation(SpriteStorage.IDEAL_PLAYER, animations, new EntityDirection[]{DOWN, UP, LEFT, RIGHT});

        getPlayerAttackImages();
    }

    private void getPlayerAttackImages() {
        attackUp1 = uTool.setUp(SpritePath.player.Attack.prePathSward + "upAttack1", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE * 2);
        attackUp2 = uTool.setUp(SpritePath.player.Attack.prePathSward + "upAttack1", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE * 2);
        attackDown1 = uTool.setUp(SpritePath.player.Attack.prePathSward + "downAttack2", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE * 2);
        attackDown2 = uTool.setUp(SpritePath.player.Attack.prePathSward + "downAttack2", GameConstant.TILE_SIZE, GameConstant.TILE_SIZE * 2);
        attackLeft1 = uTool.setUp(SpritePath.player.Attack.prePathSward + "leftAttack2", GameConstant.TILE_SIZE * 2, GameConstant.TILE_SIZE);
        attackLeft2 = uTool.setUp(SpritePath.player.Attack.prePathSward + "leftAttack2", GameConstant.TILE_SIZE * 2, GameConstant.TILE_SIZE);
        attackRight1 = uTool.setUp(SpritePath.player.Attack.prePathSward + "rightAttack2", GameConstant.TILE_SIZE * 2, GameConstant.TILE_SIZE);
        attackRight2 = uTool.setUp(SpritePath.player.Attack.prePathSward + "rightAttack2", GameConstant.TILE_SIZE * 2, GameConstant.TILE_SIZE);
    }

    public void update() {

        if (!knockBack) {
            if (attacking) {
                attacking();
            } else if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed || keyH.enterPressed) {

                if (keyH.upPressed) {
                    direction = UP;
                } else if (keyH.downPressed) {
                    direction = DOWN;
                } else if (keyH.leftPressed) {
                    direction = LEFT;
                } else if (keyH.rightPressed) {
                    direction = RIGHT;
                }

                resolvePlayerCollision();

                // IF COLLISION IS FALSE, PLAYER CAN MOVE
                if (keyH.upPressed || keyH.downPressed || keyH.leftPressed || keyH.rightPressed) {

                    if (!collisionOn) {
                        switch (direction) {
                            case UP:
                                worldY -= speed;
                                break;
                            case DOWN:
                                worldY += speed;
                                break;
                            case LEFT:
                                worldX -= speed;
                                break;
                            case RIGHT:
                                worldX += speed;
                                break;
                        }
                    }
                }

                // sprite change on each 10 frame
                super.manageSpriteCounter();

            } else spriteNum = 1;

            if (gp.keyH.shootKeyPressed && !projectile.alive && shootAvailableCounter >= 30) {

                // SET ARGUMENTS IN PROJECTILE
                projectile = new OBJ_Blade(gp, worldX + this.solidArea.x, worldY + this.solidArea.y);
                projectile.set(worldX + this.solidArea.x, worldY + this.solidArea.y, direction, true, projectile.maxLife, this, 1, 1);

                // FIX: Changed from array-vacancy logic to List.add()
                gp.addEntity(gp.currentMap(), projectile, EntityType.PROJECTILE);
                knockBack(this, projectile.userKnockBackPower, oppositeDirection(projectile.direction));

                shootAvailableCounter = 0;
            }

            // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
            super.handleInvincible();

            if (shootAvailableCounter <= 30) {
                shootAvailableCounter++;
            }
        } else {
            // Knockback logic
            this.knockBackLogic();
        }
    }

    private void resolvePlayerCollision() {
        collisionOn = false;

        // CHECK TILE COLLISION
        gp.cChecker.checkTile(this);
        // // OBJECT COLLISION
        int objIndex = gp.cChecker.checkEntity(this, gp.obj);
        pickUpObject(objIndex);
        // // OBJECT COLLISION
        int dropIndex = gp.cChecker.checkEntity(this, gp.getEntityMap(EntityType.DROP));
        pickUpDrop(dropIndex);
        // CHECK NPC COLLISION
        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
        interactNPC(npcIndex);

        gp.keyH.enterPressed = false;

        // CHECK MONSTER COLLISION
        int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
        contactMonster(monsterIndex);
        // CHECK ANIMAL COLLISION
        int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
        contactAnimal(animalIndex);
        // CHECK BUILD COLLISION
        int buildIndex = gp.cChecker.checkEntity(this, gp.build);
        checkBuild(buildIndex);
        // CHECK INTERACTIVE TILE COLLISION
        int iTileIndex = gp.cChecker.checkInteractiveTile(this, gp.iTile);
        checkInteractiveTile(iTileIndex);
    }

    @Override
    protected void knockBackLogic() {
        EntityDirection original = direction;
        direction = knockbackDirection;

        // Collision check
        collisionOn = false;

        // CHECK TILE COLLISION
        gp.cChecker.checkTile(this);
        // OBJECT COLLISION
        int objIndex = gp.cChecker.checkEntity(this, gp.obj);
        pickUpObject(objIndex);
        // OBJECT COLLISION
        int dropIndex = gp.cChecker.checkEntity(this, gp.getEntityMap(EntityType.DROP));
        pickUpDrop(dropIndex);
        // CHECK NPC COLLISION
        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
        interactNPC(npcIndex);

        knockBackCounter++;
        if (knockBackCounter >= 20 || collisionOn) {
            knockBackCounter = 0;
            knockBack = false;
            speed = defaultSpeed;
        } else if (knockBackCounter >= 10) {
            speed = -speed;
            this.knockbackDirection = oppositeDirection(knockbackDirection);
        } else {
            // IF COLLISION IS FALSE, PLAYER CAN MOVE
            switch (direction) {
                case UP:
                    worldY -= speed;
                    break;
                case DOWN:
                    worldY += speed;
                    break;
                case LEFT:
                    worldX -= speed;
                    break;
                case RIGHT:
                    worldX += speed;
                    break;
            }
        }
        direction = original;
    }

    private void attacking() {
        spriteCounter += 5;

        if (spriteCounter <= 5) {
            spriteNum = 1;
        }
        if (spriteCounter > 5 && spriteCounter <= 25) {
            spriteNum = 2;

            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = solidArea.width;
            int solidAreaHeight = solidArea.height;

            // ADJUST PLAYER'S WorldX/Y FOR THE ATTACK AREA
            switch (direction) {
                case UP:
                    worldY -= attackArea.height;
                    break;
                case DOWN:
                    worldY += attackArea.height;
                    break;
                case LEFT:
                    worldX -= attackArea.width;
                    break;
                case RIGHT:
                    worldX += attackArea.width;
                    break;
            }

            // attackArea becomes solidArea
            solidArea.width = attackArea.width;
            solidArea.height = attackArea.height;

            // check monster collision with the updated worldX, worldY and solidArea
            int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
            damageMonster(monsterIndex, this.attack, this.currentWeapon.knockBackPower);

            // check monster collision with the updated worldX, worldY and solidArea
            int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
            damageAnimal(animalIndex, this.attack);

            // check INTERACTIVE TILE collision with the updated worldX, worldY and solidArea
            int iTileIndex = gp.cChecker.checkInteractiveTile(this, gp.iTile);
            damageInteractiveTile(iTileIndex, currentWeapon.attack);

            int projectileIndex = gp.cChecker.checkEntity(this, gp.getProjectiles());
            damageProjectile(projectileIndex);

            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.width = solidAreaWidth;
            solidArea.height = solidAreaHeight;
        }
        if (spriteCounter > 25) {
            spriteNum = 1;
            spriteCounter = 0;
            keyH.enterPressed = false;
            attacking = false;
        }
    }

    private void contactAnimal(int i) {
        // FIX: Get list and check bounds/null
        List<Entity> currentAnimals = gp.animal.get(gp.currentMap());
        if (i != 999 && i < currentAnimals.size()) {
            Entity animal = currentAnimals.get(i);
            if (animal != null) {
                animal.hasBoost = true;
            }
        }
    }

    private void contactMonster(int i) {
        // FIX: Get list and check bounds/null
        List<Entity> currentMonsters = gp.monster.get(gp.currentMap());
        if (i != 999 && i < currentMonsters.size()) {
            Entity monster = currentMonsters.get(i);
            if (monster != null) {
                if (!invincible && !monster.dying) {
                    int damage = monster.attack - defense;
                    if (damage < 0) {
                        damage = 0;
                    }
                    damagePlayer(damage, 10);
                    knockBack(monster, 20, oppositeDirection(monster.direction));
                    gp.ui.addMessage("Receiving " + damage + " damage!");
                    if (life <= 0) {
//                        gp.gameState = GameConstant.dialogueState;
                        gp.ui.addMessage("You are died");
                        life = 0;
                    }
                }
            }
        }
    }

    public void damageMonster(int monsterIndex, int attack, int knockbackPower) {
        // validate default index
        if (monsterIndex != 999) {
            List<Entity> currentMapMonsters = gp.monster.get(gp.currentMap());
            // validate monster index with in bound
            if (0 > monsterIndex || monsterIndex >= currentMapMonsters.size()) {
                log.error("Damaged monster not have valid index + " + monsterIndex);
                return;
            }
            // validate monster is null
            Entity currentMonster = currentMapMonsters.get(monsterIndex);
            if (currentMonster == null) {
                log.error("Damaged monster is null + " + monsterIndex);
                return;
            }
            // validate monster should not invincible or dying
            if (!currentMonster.invincible && !currentMonster.dying) {

                knockBack(currentMonster, knockbackPower, direction);
                int damage = Math.max(0, attack - currentMonster.defense);
                currentMonster.damageReaction(damage);
                currentMonster.direction = gp.player.direction;

                if (currentMonster.life <= 0) {
                    gp.playSE(SoundManager.slimeDead); // SLIME DIE SE
                    currentMonster.invincible = false;
                    currentMonster.dying = true;
                    currentMonster.spriteNum = 0;
                    currentMonster.spriteCounter = 0;
                    generateParticle(currentMonster, currentMonster);
                    currentMonster.hpBarOn = false;
                    gp.ui.addMessage("Killed the " + currentMonster.name + "!");
                    exp += currentMonster.exp;
                } else {
                    gp.ui.addMessage(damage + " damage!");
                    currentMonster.damaging = true;
                    currentMonster.spriteNum = 1;
                    currentMonster.spriteCounter = 0;
                }
            }
        }
    }

    public void damageAnimal(int i, int attack) {
        if (i != 999) {
            if (gp.animal.get(gp.currentMap()) != null && gp.animal.get(gp.currentMap()).get(i) != null) {
                Entity currentAnimal = gp.animal.get(gp.currentMap()).get(i);
                if (!currentAnimal.invincible) {
                    int damage = attack - currentAnimal.defense;
                    if (damage <= 0) {
                        damage = 0;
                    }
                    currentAnimal.life -= damage;
                    gp.ui.addMessage(damage + " damage!");
                    currentAnimal.invincible = true;
                    currentAnimal.hpBarOn = true;
                    currentAnimal.hasBoost = true;
                    currentAnimal.direction = direction;
                    currentAnimal.actionLockCounter = 0;
                    currentAnimal.damageReaction(damage);

                    if (currentAnimal.life <= 0) {
                        currentAnimal.dying = true;
                        gp.ui.addMessage("Killed the " + currentAnimal.name + "!");
                        exp += currentAnimal.exp;
//                        gp.animal.get(gp.currentMap()).remove(i);
                    }
                }
            }
        }
    }

    public void damageInteractiveTile(int index, int attack) {

        if (index != 999 && index < gp.iTile.get(gp.currentMap()).size()) {

            // FIX: Get list
            InteractiveTile currentITiles = gp.iTile.get(gp.currentMap()).get(index);
            if (currentITiles != null && currentITiles.isDestructible() && !currentITiles.invincible) {

                currentITiles.life -= attack;
                currentITiles.invincible = true;

                //  GENERATE PARTICLE
                generateParticle(currentITiles, currentITiles);

                if (currentITiles.life <= 0) {
                    // FIX: Must .set() to replace in the list
                    gp.iTile.get(gp.currentMap()).set(index, currentITiles.getDestroyedForm());
                    gp.addEntity(gp.currentMap(), currentITiles.getDrop(), EntityType.DROP);
                }
            }
        }
    }

    private void damageProjectile(int projectileIndex) {
        if (projectileIndex != 999) {
            // FIX: Get list and check bounds
            List<Entity> currentProjectiles = gp.getEntity(gp.currentMap(), EntityType.PROJECTILE);
            if (projectileIndex >= currentProjectiles.size()) {
                log.warn("damaged Projectile index is higher than its size with index " + projectileIndex);
                return;
            }
            Entity projectile = currentProjectiles.get(projectileIndex);
            if (projectile == null) {
                log.error("damaged projectile is Null " + projectileIndex);
                return;
            }
            projectile.alive = false;
            generateParticle(projectile, projectile);
        }
    }

    private void pickUpDrop(int i) {
        // FIX: Get list and check bounds
        List<Entity> currentDrops = gp.getEntityMap(EntityType.DROP).get(gp.currentMap());
        if (i != 999 && i < currentDrops.size()) {
            Entity drop = currentDrops.get(i);
            if (drop != null && drop.alive) {

                for (Entity entity : inventory.getStorage()) {
                    if (entity.name.equalsIgnoreCase(drop.name)) {
                        entity.increment();
                        drop.alive = false; // The update loop will remove this
                        return;
                    }
                }
                if (inventory.isAvailableSpace()) {
                    drop.alive = false; // The update loop will remove this
                    inventory.addItem(drop);
                    gp.ui.addMessage(drop.name + " Collected");
                    gp.playSE(SoundManager.coin); // COIN SE
                } else gp.ui.addMessage("Inventory is full.");
            }
        }
    }

    private void pickUpObject(int i) {
        // FIX: Get list and check bounds
        List<Entity> currentObs = gp.obj.get(gp.currentMap());
        if (i != 999 && i < currentObs.size()) {
            Entity obj = currentObs.get(i);
            if (obj != null) {
                switch (obj.name) {
                    case "spike":
                        if (damageCounter == 0) {
                            gp.player.life -= 1;
                            damageCounter = 60;
                        }
                        damageCounter--;
                        break;

                    case "Normal Sward":
                        currentObs.set(i, null); // FIX: Set to null
                        currentWeapon = new OBJ_Sward_Normal(gp);
                        getAttack();
                        gp.playSE(SoundManager.coin); // COIN SE
                        break;

                    case "Normal Shield":
                        currentObs.set(i, null); // FIX: Set to null
                        currentShield = new OBJ_Shield_Normal(gp);
                        getDefense();
                        gp.playSE(SoundManager.coin); // COIN SE
                        break;

                    case "Coin":
                        currentObs.set(i, null); // FIX: Set to null
                        coin++;
                        gp.playSE(SoundManager.coin); // COIN SE
                        break;
                }
            }
        }
    }

    private void interactNPC(int i) {
        if (gp.keyH.enterPressed) {
            // FIX: Get list and check bounds
            List<Entity> currentNPCs = gp.npc.get(gp.currentMap());
            if (i != 999 && i < currentNPCs.size()) {
                Entity npc = currentNPCs.get(i);
                if (npc != null) {
                    gp.setDialogueState();
                    npc.speak();
                }
            } else {
                attacking = true;
            }
        }
    }

    public void draw(Graphics2D g2) {

        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        if (attacking) {
            switch (direction) {
                case UP:
                    tempScreenY = screenY - GameConstant.TILE_SIZE;
                    if (spriteNum == 1 || spriteNum == 3) {
                        image = attackUp1;
                    } else if (spriteNum == 2 || spriteNum == 4) {
                        image = attackUp2;
                    }
                    break;

                case DOWN:
                    if (spriteNum == 1 || spriteNum == 3) {
                        image = attackDown1;
                    } else if (spriteNum == 2 || spriteNum == 4) {
                        image = attackDown2;
                    }
                    break;

                case LEFT:
                    tempScreenX = screenX - GameConstant.TILE_SIZE;
                    if (spriteNum == 1 || spriteNum == 3) {
                        image = attackLeft1;
                    } else if (spriteNum == 2 || spriteNum == 4) {
                        image = attackLeft2;
                    }
                    break;

                case RIGHT:
                    if (spriteNum == 1 || spriteNum == 3) {
                        image = attackRight1;
                    } else if (spriteNum == 2 || spriteNum == 4) {
                        image = attackRight2;
                    }
                    break;
            }
        } else {
            if (knockBack) spriteNum = 2;
            image = animations.get(direction)[spriteNum - 1];
        }

        drawShadow(g2, tempScreenX - 2, tempScreenY + 42, GameConstant.TILE_SIZE);

        if (invincible) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        }

        // PLAYER
        g2.drawImage(image, tempScreenX, tempScreenY, null);

        // DEBUG
        if (gp.isDebugOn()) {
            g2.setColor(Color.RED);
            g2.drawRect(tempScreenX + solidArea.x, tempScreenY + solidArea.y, solidArea.width, solidArea.height);
        }

        // RESET ALPHA
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

    private void checkBuild(int i) {
    }

    private void checkInteractiveTile(int i) {
    }

    // getters
    public Inventory getInventory() {
        return this.inventory;
    }

    public void teleport(GameMap map, int col, int row) {
        gp.setCurrentMap(map);
        this.worldX = GameConstant.TILE_SIZE * col;
        this.worldY = GameConstant.TILE_SIZE * row;
    }
}