package src.main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.AlphaComposite;
import java.security.SecureRandom;
import java.util.*;

import src.collision.CollisionChecker;
import src.collision.CollisionDetector;
import src.entity.Entity;
import src.entity.Player;
import src.entity.tiles.interactive.InteractiveTile;
import src.utilz.enums.GameTimeSate;
import src.enviroment.EnvironmentManager;
import src.inputs.KeyHandler;
import src.inputs.MouseInputs;
import src.resource.Config;
import src.resource.GameSettings;
import src.resource.SoundManager;
import src.settings.GameTime;
import src.tile.TileManager;
import src.ui.UI;
import src.utilz.Calculate;
import src.utilz.Constants;
import src.utilz.CustomLogging;
import src.utilz.enums.GameMap;

import javax.swing.*;

public class GamePanel extends JPanel implements Runnable
{
    // DEBUG
    private boolean debug = true;
    private final CustomLogging log = CustomLogging.instance(this.getClass().getName());

    // SCREEN SETTINGS
    public final int tileSize = Constants.tileSize; //48 x 48

    public final int maxScreenCols;
    public final int maxScreenRows;
    public final int screenWidth; // 40*48 = 1920
    public final int screenHeight; // 22*48 = 1056

    // GAME LOADING
    private boolean loading = false;
    private boolean initClasses = false;
    private int loadCount = 0;
    private int loadBar = 0;
    private final int maxLoadBar = 10;

    // STATES OF LOADING
    private boolean CLASSES_INIT = false;
    private boolean CONFIG_LOAD = false;
    private boolean ASSETS_SET = false;

    // GAME STATE
    private int gameState;
    private final GameTime gameTime;

    // DAY OR NIGHT TIME
    public int currentMode = Constants.DAY_MODE;

    //World Settings  // MY SCREEN 1920 X 1080
    public final int worldWidth = tileSize * Constants.MAX_WORLD_COL;
    public final int worldHeight = tileSize * Constants.MAX_WORLD_ROW;

    // MAPS
    private GameMap currentMap = GameMap.OPEN_WORLD;

    // SYSTEM
    public final KeyHandler keyH;
    public final MouseInputs mouseInputs;
    private Thread gameThread;

    // Require classes
    public UI ui;
    public SoundManager se;
    public SoundManager music;
    public SecureRandom random = new SecureRandom();
    public Config config;
    public TileManager tileM;
    public AssetSetter aSetter;
    public EventHandler eHandler;
    public CollisionChecker cChecker;
    public CollisionDetector cDetector;
    public EnvironmentManager eManager;

    // ENTITY AND OBJECTS
    public Player player;
    public final Map<GameMap, List<Entity>> npc = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> obj = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> monster = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> build = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> animal = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<InteractiveTile>> iTile = new EnumMap<>(GameMap.class);
    private final Map<GameMap, List<Entity>> projectile = new EnumMap<>(GameMap.class);
    public final Map<GameMap, List<Entity>> drop = new EnumMap<>(GameMap.class);

    public ArrayList<Entity> particleList = new ArrayList<>();
    // public ArrayList<Entity> projectileList = new ArrayList<>();
    public ArrayList<Entity> entityList = new ArrayList<Entity>();

    public final int maxWorldRow = Constants.MAX_WORLD_ROW;
    public final int maxWorldCol = Constants.MAX_WORLD_COL;

    public GamePanel(KeyHandler keyH, int frameWidth, int frameHeight) {

        log.mark("the_game_is_start_now");

        GameSettings.instantiate();

        maxScreenCols = Calculate.getPossibleCol(frameWidth);
        maxScreenRows = Calculate.getPossibleRow(frameHeight);

        this.keyH = keyH;
        this.addKeyListener(keyH);
        keyH.setValue(this);

        gameTime = new GameTime(this);

        mouseInputs = new MouseInputs(this);
        this.addMouseListener(mouseInputs);
        this.addMouseMotionListener(mouseInputs);

        screenWidth = maxScreenCols * tileSize;
        screenHeight = maxScreenRows * tileSize;

        this.setLayout(null);
        this.setBounds(Constants.EXTRA_X, Constants.EXTRA_Y, screenWidth, screenHeight);
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        gameState = Constants.loadingState;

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
                tileM = new TileManager(this);
                loadClass = "tile manager";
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
            case 6 -> {
                aSetter = new AssetSetter(this);
                loadClass = "asset setter";
            }
            case 7 -> {
                eHandler = new EventHandler(this);
                loadClass = "event handler";
            }
            case 8 -> {
                cChecker = new CollisionChecker(this);
                loadClass = "collision checker";
            }
            case 9 -> {
                cDetector = new CollisionDetector(this);
                loadClass = "collision detector";
            }
            case 10 -> {
                eManager = new EnvironmentManager(this);
                loadClass = "environment manager";
            }
        }
        log.scratch("classes loading", "Loading "+loadClass+" takes");

        loadCount++;
        if (loadCount > maxLoadBar) {
            CLASSES_INIT = true;
            loading = false;
            gameState = Constants.titleState;
            log.info("classes are loaded successfully");
        }


    }
    private void setAssets() {
        long start = System.currentTimeMillis();
        aSetter.setNPC();
        aSetter.setMonster();
        aSetter.setObject();
        aSetter.setBuild();
        aSetter.setAnimal();
        aSetter.setInteractiveTile();
        eManager.setUp();
        config.loadConfig();
        long end = System.currentTimeMillis();
        log.info("asset settings completed in "+(end - start) + " ms");
    }
    public void startGameThread()
    {
        gameThread = new Thread(this);
        gameThread.start();
        // music.setFile(0);
    }
    public void run()
    {
        log.debug("Game Starts loading resources");
        long start = System.currentTimeMillis();
        while (!loading) {
            updateLoadingScreen();
            repaint();
        }
        long end = System.currentTimeMillis();
        log.info("all resources loaded in " + (end - start) + " ms");

        double drawInterval = (double) 1000000000 / Constants.FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;
        log.info("Game loop starts..");

        int loopFrameCounter = 0;
        log.scratch("the_game_is_start_now", "now game starts");
        while (gameThread != null) {

            if (this.isPlayState()) {
                gameTime.update();
            }

            update();

            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime/1000000;

                if(remainingTime < 0) {
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime = nextDrawTime + drawInterval;
            } catch (InterruptedException e) {
                log.error("Game run error :"+e.getMessage());
            }
        }
    }
    private void update()
    {
        // TITLE STATE
        if(gameState == Constants.titleState) {
            // NOTHING TO DO
        }
        // PLAY STATE
        else if(this.isPlayState()) {

            // PLAYER
            player.update();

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
                    currentDrops.add(m.getDrop()); // Add drop to the drop list
                    ui.addMessage("monster dead : " + m.name);
                    monsterIter.remove(); // Remove dead monster from the list

                    // Optional: Respawn logic
                    // aSetter.respawnMonster(m);
                    // Don't just add a new one, or your list will grow forever
                }
            }

            // UPDATE NPCs
            for (Entity n : currentNPCs) {
                n.update();
            }

            // UPDATE ANIMALS
            for (Entity a : currentAnimals) {
                a.update();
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
                    dropIter.remove(); // Remove picked-up or timed-out drop
                }
            }

            // UPDATE INTERACTIVE TILES
            for (InteractiveTile it : currentITiles) {
                it.update();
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
        
        // PAUSE STATE
        else if(gameState == Constants.pauseState) {
            // NOTHING
        }
    }

    @Override
    public void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D)g;

        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(0, 0, getWidth(), getHeight());

        if(gameState == Constants.titleState) {
            ui.draw(g2);
        }
        else if(gameState >= Constants.playState) {
            
            tileM.draw(g2);
            // ADD ENTITIES
            entityList.add(player);

            // Just add all entities from the lists for the current map
            entityList.addAll(obj.get(currentMap));
            entityList.addAll(drop.get(currentMap));
            entityList.addAll(monster.get(currentMap));
            entityList.addAll(animal.get(currentMap));
            entityList.addAll(projectile.get(currentMap));
            entityList.addAll(particleList);
            entityList.addAll(npc.get(currentMap));
            entityList.addAll(build.get(currentMap));
            entityList.addAll(iTile.get(currentMap));

            // SORTING ENTITY "worldY"
            entityList.sort(Comparator.comparingInt(e -> e.getWorldY() + e.solidArea.y));

            // DRAW ALL ENTITIES
            for (Entity entity : entityList) {
                entity.draw(g2);
            }
            // CLEAR ENTITY LIST
            entityList.clear();

            // Night MODE
            if(currentMode == Constants.NIGHT_MODE || gameTime.isNight() || currentMap.equals(GameMap.DUNGEON)) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
                g2.setColor(Color.BLACK);
                g2.fillRect(0, 0, screenWidth, screenHeight);
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            }

            // DRAW ENVIRONMENT MANAGER
             eManager.draw(g2);
            // DAR GAME UI
            ui.draw(g2);

            if (debug) eHandler.draw(g2);
        }
        else if(gameState == Constants.loadingState) {
            ui.draw(g2);
        }

        g2.dispose();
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

        if(!CLASSES_INIT) {
            initiateClasses();
        }
        else if(!CONFIG_LOAD) {
            config.loadConfig();
            CONFIG_LOAD = true;
            loadCount++;
        }
        else if(!ASSETS_SET) {
            this.setAssets();
            ASSETS_SET = true;
            loadCount++;
        }

        if(CLASSES_INIT && CONFIG_LOAD && ASSETS_SET) {
            loading = true;
        }
    }

    public void setCurrentMap(GameMap map) {
        this.currentMap = map;
    }
    public GameMap currentMap() {
        return this.currentMap;
    }
    public int getMaxWorldCol() {
        return this.maxWorldCol;
    }

    public void toggleDebug() {
        debug = !debug;
    }

    public int getMaxWorldRow() {
        return this.maxWorldRow;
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

    public int getLoadBar() {
        return loadBar;
    }

    public void setLoadBar(int loadBar) {
        this.loadBar = loadBar;
    }

    public boolean isInitClasses() {
        return initClasses;
    }

    public void setInitClasses(boolean initClasses) {
        this.initClasses = initClasses;
    }

    public GameTime getGameTime() {
        return this.gameTime;
    }

    public GameTimeSate getCurrentTimeSate() {
        return gameTime.getState();
    }

    public int getGameState() {
        return gameState;
    }

    public void setGameState(int gameState) {
        this.gameState = gameState;
    }

    public boolean isOptionState() {
        return this.gameState == Constants.optionState;
    }

    public boolean isCharacterState() {
        return this.gameState == Constants.characterState;
    }

    public boolean isDialogueState() {
        return this.gameState == Constants.dialogueState;
    }

    public boolean isPauseState() {
        return this.gameState == Constants.pauseState;
    }

    public boolean isPlayState() {
        return this.gameState == Constants.playState;
    }

    public boolean isTitleState() {
        return this.gameState == Constants.titleState;
    }

    public void setPlayState() {
        this.gameState = Constants.playState;
    }

    public void setOptionState() {
        this.gameState = Constants.optionState;
    }

    public void setCharacterState() {
        this.gameState = Constants.characterState;
    }

    public void setPauseState() {
        this.gameState = Constants.pauseState;
    }

    public void setDialogueState() {
        gameState = Constants.dialogueState;
    }

    public void setTitleState() {
        this.gameState = Constants.titleState;
    }

    public String getRealTime() {
        return gameTime.getRealTime();
    }

    public boolean isValidCoordinate(int col, int row) {
        return col >= 0 && row >= 0 && col < maxWorldCol && row < maxWorldRow;
    }

    public List<Entity> getCurrentMapProjectiles() {
        if (!projectile.containsKey(currentMap)) {
            return new ArrayList<>();
        }
        return projectile.get(currentMap);
    }

    public Map<GameMap, List<Entity>> getProjectiles() {
        return projectile;
    }
}
