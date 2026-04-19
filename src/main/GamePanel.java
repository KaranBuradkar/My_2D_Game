package src.main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.security.SecureRandom;
import java.util.*;

import src.system.*;
import src.collision.CollisionDetector;
import src.entity.Entity;
import src.entity.Player;
import src.entity.newSystem.InteractiveTile;
import src.storage.SpriteStorage;
import src.world.WorldMap;
import src.utilz.GameConstant;
import src.utilz.enums.EntityType;
import src.utilz.enums.GameState;
import src.utilz.enums.GameTimeSate;
import src.enviroment.EnvironmentManager;
import src.inputs.KeyHandler;
import src.inputs.MouseInputs;
import src.resource.Config;
import src.resource.GameSettings;
import src.settings.GameTime;
import src.world.TileManager;
import src.ui.UI;
import src.utilz.CustomLogging;
import src.utilz.enums.GameMap;

import javax.swing.*;

import static src.utilz.GameConstant.TILE_SIZE;

public class GamePanel extends JPanel {

    // DEBUG
    private boolean debug = false;
    private final CustomLogging log = CustomLogging.instance(this.getClass().getName());

    public final int maxScreenCols;
    public final int maxScreenRows;
    public final int screenWidth; // 40*48 = 1920
    public final int screenHeight; // 22*48 = 1056

    // GAME LOADING
    private boolean loading = false;
    private final int maxLoadBar = 10;
    private int loadCount = 0;

    // STATES OF LOADING
    private boolean CLASSES_INIT = false;
    private boolean CONFIG_LOAD = false;
    private boolean ASSETS_SET = false;

    // GAME STATE
    private GameState currentState = GameState.LOADING;
    private final GameTime gameTime = new GameTime(this);
    // MAPS
    private GameMap currentMap = GameMap.OPEN_WORLD;

    // SYSTEM
    public final KeyHandler keyH;
    public final MouseInputs mouseInputs;

    // Require classes
    public final UI ui;
    public SoundManager se;
    public SoundManager music;
    public final SecureRandom random = new SecureRandom();
    public Config config;
    public WorldMap worldMap;
    public TileManager tileM;
    public AssetSetter aSetter;
    public EventHandler eHandler;
    public CollisionChecker cChecker;
    public CollisionDetector cDetector;
    public EnvironmentManager eManager;
    private final GameSystemManager manager = new GameSystemManager();

    // ENTITY AND OBJECTS
    public Player player;
    public final Map<GameMap, List<Entity>> npc = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> obj = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> monster = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> build = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> animal = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<InteractiveTile>> iTile = new EnumMap<>(GameMap.class);
    private final Map<GameMap, List<Entity>> projectile = new EnumMap<>(GameMap.class);
    private final Map<GameMap, List<Entity>> drop = new EnumMap<>(GameMap.class);

    private final List<Entity> particleList = new ArrayList<>();
    private final List<Entity> entityList = new ArrayList<>();

    public GamePanel(KeyHandler keyH, int frameWidth, int frameHeight) {

        log.mark("the_game_is_start_now");

        GameSettings.instantiate();

        maxScreenCols = frameWidth / GameConstant.TILE_SIZE;
        maxScreenRows = frameHeight / GameConstant.TILE_SIZE;

        // screen dimensions
        screenWidth = maxScreenCols * TILE_SIZE;
        screenHeight = maxScreenRows * TILE_SIZE;
        int extraX = Math.abs(frameWidth - screenWidth) / 2;
        int extraY = Math.abs(frameHeight - screenHeight) / 2;
        // game panel settings
        this.setLayout(null);
        this.setBounds(extraX, extraY, screenWidth, screenHeight);
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        // Keyboard setups
        this.keyH = keyH;
        this.addKeyListener(keyH);
        this.keyH.setValue(this);

        // Mouse setup
        mouseInputs = new MouseInputs(this);
        this.addMouseListener(mouseInputs);
        this.addMouseMotionListener(mouseInputs);

        // Game System manager
        manager.register(new LoadingSystem());
        manager.initializeAll(this);

        // Add this loop in your setup
        for (GameMap map : GameMap.values()) {
            npc.put(map, new ArrayList<>());
            obj.put(map, new ArrayList<>());
            monster.put(map, new ArrayList<>());
            build.put(map, new ArrayList<>());
            animal.put(map, new ArrayList<>());
            iTile.put(map, new ArrayList<>());
            projectile.put(map, new ArrayList<>());
            drop.put(map, new ArrayList<>());
        }

        // SYSTEM CLASSES INITIALIZATION
        ui = new UI(this);
    }

    public void initiateClasses() {

        String loadClass = "";
        log.mark("classes loading");
        switch (loadCount) {
            case 0 -> {
                tileM = new TileManager();
                worldMap = new WorldMap(this, tileM);
                loadClass = "world manager and World map";
            }
            case 1 -> {
                se = new SoundManager();
                loadClass = "sound effects";
            }
            case 2 -> {
                music = new SoundManager();
                loadClass = "music";
            }
            case 3 -> {
                config = new Config(this);
                loadClass = "config";
            }
            case 4 -> {
                player = new Player(this, keyH);
                loadClass = "player";
            }
            case 5 -> {
                aSetter = new AssetSetter(this);
                loadClass = "asset setter";
            }
            case 6 -> {
                eHandler = new EventHandler(this);
                manager.register(eHandler);
                manager.initializeAll(this);
                loadClass = "event handler";
            }
            case 7 -> {
                cChecker = new CollisionChecker(this);
                loadClass = "collision checker";
            }
            case 8 -> {
                cDetector = new CollisionDetector(this);
                loadClass = "collision detector";
            }
            case 9 -> {
                eManager = new EnvironmentManager(this);
                loadClass = "environment manager";
            }
        }
        log.scratch("classes loading", "Loading " + loadClass + " takes");

        loadCount++;
        if (loadCount > maxLoadBar) {
            CLASSES_INIT = true;
            loading = false;
            currentState = GameState.TITLE;
            log.info("classes are loaded successfully");
        }


    }

    private void setAssets() {

        log.mark("sprite_storage");
        if (SpriteStorage.instantiate()) {
            log.scratch("sprite_storage", "SpriteStorage.class is initialized");
        }

        long start = System.currentTimeMillis();
        aSetter.setNPC();
        aSetter.setMonster();
        aSetter.setObject();
        aSetter.setBuild();
        aSetter.setAnimal();
        aSetter.setInteractiveTile();
        aSetter.setTeleport();

        eManager.setUp();

        config.loadConfig();
        long end = System.currentTimeMillis();
        log.info("asset settings completed in " + (end - start) + " ms");
    }

    public void startGameThread() {

        log.debug("Game Starts loading resources");
        long start = System.currentTimeMillis();
        while (!loading) {
            updateLoadingScreen();
            repaint();
        }
        long end = System.currentTimeMillis();
        log.info("all resources loaded in " + (end - start) + " ms");

        log.info("Game loop starts..");
        log.scratch("the_game_is_start_now", "now game starts");

        GameLoop loop = new GameLoop(manager, gameTime, this);
        Thread t1 = new Thread(loop);
        t1.start();
    }

    void update() {

        // PLAY STATE
        if (this.isPlayState()) {

            // PLAYER
            player.update();
            // Update All system
            manager.update();

            // Get the lists for the current map
            List<Entity> currentMonsters = monster.get(currentMap);
            List<Entity> currentDrops = drop.get(currentMap);
            List<Entity> currentNPCs = npc.get(currentMap);
            List<Entity> currentAnimals = animal.get(currentMap);
            List<Entity> currentProjectiles = projectile.get(currentMap);
            List<InteractiveTile> currentITiles = iTile.get(currentMap);

            // UPDATE MONSTERS (using an iterator to safely remove dead ones)
            Iterator<Entity> monsterIter = currentMonsters.iterator();
            while (monsterIter.hasNext()) {
                Entity m = monsterIter.next();
                if (m.alive && !m.dying) {
                    m.update();
                } else if (!m.alive) {
                    Entity nDrop = m.getDrop();
                    if (nDrop == null) {
                        log.debug("There is no drop for " + m.getClass().getPackageName());
                    } else this.addEntity(currentMap, nDrop, EntityType.DROP);
                    ui.addMessage("monster dead : " + m.name);
                    monsterIter.remove(); // Remove dead monster from the list
                }
            }

            // UPDATE NPCs
            for (Entity n : currentNPCs) {
                n.update();
            }

            // UPDATE ANIMALS
            Iterator<Entity> animalIter = currentAnimals.iterator();
            while (animalIter.hasNext()) {
                Entity a = animalIter.next();
                if (a.alive && !a.dying) {
                    a.update();
                } else if (!a.alive) {
                    Entity nDrop = a.getDrop();
                    if (nDrop == null) {
                        log.debug("There is no drop for " + a.getClass().getPackageName());
                    } else this.addEntity(currentMap, nDrop, EntityType.DROP);
                    ui.addMessage("animal dead : " + a.name);
                    animalIter.remove();
                }
            }

            // UPDATE PROJECTILES
            Iterator<Entity> projIter = currentProjectiles.iterator();
            while (projIter.hasNext()) {
                Entity p = projIter.next();
                p.update();
                if (!p.alive) {
                    projIter.remove(); // Remove dead projectile
                }
            }

            // UPDATE DROPS
            Iterator<Entity> dropIter = currentDrops.iterator();
            while (dropIter.hasNext()) {
                Entity d = dropIter.next();
                if (d.alive && !d.dying) {
                    d.update();
                } else if (!d.alive) {
                    playSE(SoundManager.coin);
                    dropIter.remove(); // Remove picked-up or timed-out drop
                }
            }

            // UPDATE INTERACTIVE TILES
            Iterator<InteractiveTile> iTileIter = currentITiles.iterator();
            while (iTileIter.hasNext()) {
                Entity a = iTileIter.next();
                if (a.alive && !a.dying) {
                    a.update();
                } else if (!a.alive) {
                    Entity nDrop = a.getDrop();
                    if (nDrop == null) {
                        log.debug("There is no drop for " + a.getClass().getPackageName());
                    } else this.addEntity(currentMap, nDrop, EntityType.DROP);
                    iTileIter.remove();
                }
            }

            // UPDATE PARTICLES
            Iterator<Entity> iter = particleList.iterator();
            while (iter.hasNext()) {
                Entity p = iter.next();
                p.update();
                if (!p.alive) {
                    iter.remove();  // Remove particleList from the list when it's no longer alive
                }
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;

        manager.initializeG2(g2);

        if (currentState.ordinal() >= GameState.PLAY.ordinal()) {

            worldMap.draw(g2);

            // Make a snapshot
            List<Entity> drawList;
            synchronized (this) {
                collectEntitiesForDrawing();
                drawList = new ArrayList<>(entityList);
                entityList.clear();
            }

            drawList.sort(Comparator.comparingInt(e -> e.getWorldY() + e.solidArea.y));

            for (Entity entity : drawList) {
                entity.draw(g2);
            }

            // DRAW ENVIRONMENT MANAGER
            eManager.draw(g2);
        }

        ui.draw(g2);
        manager.render();

        g2.dispose();
    }

    private void collectEntitiesForDrawing() {
        // Populate the list for the current map, ensuring Player is included
        entityList.add(player);
        entityList.addAll(obj.get(currentMap));
        entityList.addAll(drop.get(currentMap));
        entityList.addAll(monster.get(currentMap));
        entityList.addAll(animal.get(currentMap));
        entityList.addAll(projectile.get(currentMap));
        entityList.addAll(particleList);
        entityList.addAll(npc.get(currentMap));
        entityList.addAll(build.get(currentMap));
        entityList.addAll(iTile.get(currentMap));
        // Note: This order ensures all entities for the current map are collected.
    }

    // MUSICS
    public void playMusic(int i) {
        music.play(i);
        music.loop(i);
    }

    public void stopMusic(int i) {
        music.stop(i);
    }

    public void playSE(int i) {
        se.play(i);
    }

    public void updateLoadingScreen() {

        if (!CLASSES_INIT) {
            initiateClasses();
        } else if (!CONFIG_LOAD) {
            config.loadConfig();
            CONFIG_LOAD = true;
            loadCount++;
        } else if (!ASSETS_SET) {
            this.setAssets();
            ASSETS_SET = true;
            loadCount++;
        }

        if (CLASSES_INIT && CONFIG_LOAD && ASSETS_SET) {
            loading = true;
        }
    }

    public void setCurrentMap(GameMap map) {
        this.currentMap = map;
    }

    public GameMap currentMap() {
        return this.currentMap;
    }

    public void toggleDebug() {
        debug = !debug;
    }

    public boolean isDebugOn() {
        return this.debug;
    }

    public int getLoadCount() {
        return this.loadCount;
    }

    public int getMaxLoadBar() {
        return maxLoadBar;
    }

    public GameTime getGameTime() {
        return this.gameTime;
    }

    public GameTimeSate getCurrentTimeSate() {
        return gameTime.getState();
    }

    public GameState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(GameState currentState) {
        this.currentState = currentState;
    }

    public boolean isOptionState() {
        return this.currentState == GameState.OPTION;
    }

    public boolean isCharacterState() {
        return this.currentState == GameState.CHARACTER;
    }

    public boolean isDialogueState() {
        return this.currentState == GameState.DIALOGUE;
    }

    public boolean isPauseState() {
        return this.currentState == GameState.PAUSE;
    }

    public boolean isPlayState() {
        return this.currentState == GameState.PLAY;
    }

    public boolean isTitleState() {
        return this.currentState == GameState.TITLE;
    }

    public void setPlayState() {
        this.currentState = GameState.PLAY;
    }

    public void setOptionState() {
        this.currentState = GameState.OPTION;
    }

    public void setCharacterState() {
        this.currentState = GameState.CHARACTER;
    }

    public void setPauseState() {
        this.currentState = GameState.PAUSE;
    }

    public void setDialogueState() {
        currentState = GameState.DIALOGUE;
    }

    public void setTitleState() {
        this.currentState = GameState.TITLE;
    }

    public String getRealTime() {
        return gameTime.getRealTime();
    }

    public boolean isValidCoordinate(int col, int row) {
        return col >= 0 && row >= 0 && col < worldMap.getMaxCol(currentMap) && row < worldMap.getMaxRow(currentMap);
    }

    public Map<GameMap, List<Entity>> getProjectiles() {
        return projectile;
    }

    public Map<GameMap, List<Entity>> getEntityMap(EntityType entityType) {
        switch (entityType) {
            case DROP -> {
                return drop;
            }

            case PROJECTILE -> {
                return projectile;
            }
        }
        return drop;
    }

    public List<Entity> getEntity(GameMap map, EntityType entityType) {
        switch (entityType) {
            case NPC -> {
                if (npc.containsKey(map)) {
                    return npc.get(map);
                }
            }

            case PROJECTILE -> {
                if (projectile.containsKey(map)) {
                    return projectile.get(map);
                }
            }

            case MONSTER -> {
                if (monster.containsKey(map)) {
                    return monster.get(map);
                }
            }

            case DROP -> {
                if (drop.containsKey(map)) {
                    return drop.get(map);
                }
            }
        }
        return new ArrayList<>();
    }

    public void addEntity(GameMap map, Entity newEntity, EntityType entityType) {
        switch (entityType) {
            case NPC -> {
                if (npc.containsKey(map)) {
                    npc.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case PROJECTILE -> {
                if (projectile.containsKey(map)) {
                    projectile.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case MONSTER -> {
                if (monster.containsKey(map)) {
                    monster.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case DROP -> {
                if (drop.containsKey(map)) {
                    drop.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case PARTICLE -> {
                particleList.add(newEntity);
                entityList.add(newEntity);
            }
        }
    }

    public void removeEntity(GameMap map, Entity newEntity, EntityType entityType) {
        switch (entityType) {
            case NPC -> {
                if (npc.containsKey(map)) {
                    npc.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case PROJECTILE -> {
                if (projectile.containsKey(map)) {
                    projectile.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case MONSTER -> {
                if (monster.containsKey(map)) {
                    monster.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }

            case DROP -> {
                if (drop.containsKey(map)) {
                    drop.get(map).add(newEntity);
                    entityList.add(newEntity);
                }
            }
        }
    }
}
