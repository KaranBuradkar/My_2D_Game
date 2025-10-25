package src.main;

import src.entity.animals.Animal_Chicken;
import src.entity.build.BUILD_House;
import src.entity.Entity;
import src.entity.monster.MON_BlueBabySlime;
import src.entity.monster.MON_NewSlime;
import src.entity.npc.NPC_Guard;
import src.entity.tiles.interactive.IT_DungeonEntry;
import src.entity.tiles.interactive.IT_DungeonExit;
import src.entity.tiles.interactive.IT_HouseGate;
import src.entity.monster.MON_RedSlime;
import src.entity.npc.NPC_OldMan;
import src.entity.object.OBJ_CraftTable;
import src.entity.tiles.interactive.IT_DryTree;
import src.utilz.Constants;
import src.utilz.enums.GameMap;

public class AssetSetter {
    
    private final GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject() {
        gp.obj.get(GameMap.OPEN_WORLD).add(new OBJ_CraftTable(gp, gp.tileSize * 33, gp.tileSize * 33));
    }

    public void setBuild() {
        int mapNum = 0;
        gp.build.get(GameMap.OPEN_WORLD).add(new BUILD_House(gp, gp.tileSize * 15, gp.tileSize * 10));
    }

    public void setNPC() {
        int mapNum = 0;
        gp.npc.get(GameMap.OPEN_WORLD).add(new NPC_OldMan(gp, gp.tileSize * 30, gp.tileSize * 33));

        gp.npc.get(GameMap.VILLAGE).add(new NPC_OldMan(gp, gp.tileSize * 30, gp.tileSize * 30));
        gp.npc.get(GameMap.VILLAGE).add(new NPC_Guard(gp, gp.tileSize * 36, gp.tileSize * 39));
    }

    public void setMonster() {
        gp.monster.get(GameMap.OPEN_WORLD).add(setRedSlimeMonster(gp, 35, 20, GameMap.OPEN_WORLD));
        gp.monster.get(GameMap.OPEN_WORLD).add(new MON_BlueBabySlime(gp, 10* gp.tileSize, 20* gp.tileSize));
        gp.monster.get(GameMap.OPEN_WORLD).add(new MON_BlueBabySlime(gp, 14* gp.tileSize, 34* gp.tileSize));

        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 20, 30, GameMap.DUNGEON));
        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 22, 22, GameMap.DUNGEON));
        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 10, 35, GameMap.DUNGEON));
        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 11, 40, GameMap.DUNGEON));

        gp.monster.get(GameMap.DUNGEON).add(new MON_NewSlime(gp, 33, 33));

        gp.monster.get(GameMap.VILLAGE).add(setRedSlimeMonster(gp, 11, 40, GameMap.VILLAGE));
    }

    public void setAnimal() {
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 8 * gp.tileSize, 40 * gp.tileSize, GameMap.OPEN_WORLD));
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 30 * gp.tileSize, 35 * gp.tileSize, GameMap.OPEN_WORLD));
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 25 * gp.tileSize, 39 * gp.tileSize, GameMap.OPEN_WORLD));
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 10 * gp.tileSize, 33 * gp.tileSize, GameMap.OPEN_WORLD));
    }

    public void setInteractiveTile() {
        gp.iTile.get(GameMap.OPEN_WORLD).add(new IT_DryTree(gp, (25), 30));
        gp.build.get(GameMap.OPEN_WORLD).add(new IT_DungeonEntry(gp, 46, 65));
        gp.build.get(GameMap.DUNGEON).add(new IT_HouseGate(gp, 43, 18));
        gp.build.get(GameMap.DUNGEON).add(new IT_DungeonExit(gp, 23, 42));
    }

    private MON_RedSlime setRedSlimeMonster(GamePanel gp, int col, int row, GameMap gameMap) {
        return new MON_RedSlime(gp, col * gp.tileSize, row * gp.tileSize, gameMap);
    }
}
