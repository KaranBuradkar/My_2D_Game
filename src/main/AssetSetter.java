package src.main;

import src.entity.animals.Animal_Chicken;
import src.entity.animals.Animal_Rabbit;
import src.entity.build.BUILD_House;
import src.entity.monster.MON_BlueBabySlime;
import src.entity.monster.MON_NewSlime;
import src.entity.newSystem.EntityPool;
import src.entity.npc.NPC_Guard;
import src.entity.tiles.interactive.IT_DungeonEntry;
import src.entity.tiles.interactive.IT_DungeonExit;
import src.entity.tiles.interactive.IT_HouseGate;
import src.entity.monster.MON_RedSlime;
import src.entity.npc.NPC_OldMan;
import src.entity.object.OBJ_CraftTable;
import src.entity.newSystem.IT_DryTree;
import src.events.Event;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.GameMap;

public class AssetSetter {
    
    private final GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject() {
        gp.obj.get(GameMap.OPEN_WORLD).add(new OBJ_CraftTable(gp, GameConstant.TILE_SIZE * 33, GameConstant.TILE_SIZE * 33));
    }

    public void setBuild() {
        gp.build.get(GameMap.OPEN_WORLD).add(new BUILD_House(gp, 4 * GameConstant.TILE_SIZE, 4 * GameConstant.TILE_SIZE));
//        gp.build.get(GameMap.VILLAGE).add(new Teleportal(gp, 54, 98));
    }

    public void setNPC() {
        gp.npc.get(GameMap.OPEN_WORLD).add(new NPC_OldMan(gp, GameConstant.TILE_SIZE * 30, GameConstant.TILE_SIZE * 33));

        gp.npc.get(GameMap.VILLAGE).add(new NPC_OldMan(gp, GameConstant.TILE_SIZE * 30, GameConstant.TILE_SIZE * 30));
        gp.npc.get(GameMap.VILLAGE).add(new NPC_Guard(gp, GameConstant.TILE_SIZE * 44, GameConstant.TILE_SIZE * 80));
    }

    public void setMonster() {
        gp.monster.get(GameMap.OPEN_WORLD).add(setRedSlimeMonster(gp, 35, 20, GameMap.OPEN_WORLD));
        gp.monster.get(GameMap.OPEN_WORLD).add(new MON_BlueBabySlime(gp, 10* GameConstant.TILE_SIZE, 20* GameConstant.TILE_SIZE));
        gp.monster.get(GameMap.OPEN_WORLD).add(new MON_BlueBabySlime(gp, 14* GameConstant.TILE_SIZE, 34* GameConstant.TILE_SIZE));

        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 20, 30, GameMap.DUNGEON));
        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 22, 22, GameMap.DUNGEON));
        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 10, 35, GameMap.DUNGEON));
        gp.monster.get(GameMap.DUNGEON).add(setRedSlimeMonster(gp, 11, 40, GameMap.DUNGEON));

        gp.monster.get(GameMap.DUNGEON).add(new MON_NewSlime(gp, 33, 33));

        gp.monster.get(GameMap.VILLAGE).add(setRedSlimeMonster(gp, 11, 40, GameMap.VILLAGE));
    }

    public void setAnimal() {
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 8 * GameConstant.TILE_SIZE, 40 * GameConstant.TILE_SIZE, GameMap.OPEN_WORLD));
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 30 * GameConstant.TILE_SIZE, 35 * GameConstant.TILE_SIZE, GameMap.OPEN_WORLD));
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 25 * GameConstant.TILE_SIZE, 39 * GameConstant.TILE_SIZE, GameMap.OPEN_WORLD));
        gp.animal.get(GameMap.OPEN_WORLD).add(new Animal_Chicken(gp, 10 * GameConstant.TILE_SIZE, 33 * GameConstant.TILE_SIZE, GameMap.OPEN_WORLD));

        gp.animal.get(GameMap.VILLAGE).add(new Animal_Chicken(gp, 10 * GameConstant.TILE_SIZE, 37 * GameConstant.TILE_SIZE, GameMap.VILLAGE));

        gp.animal.get(GameMap.VILLAGE).add(new Animal_Rabbit(gp, 10 * GameConstant.TILE_SIZE, 33 * GameConstant.TILE_SIZE));
        gp.animal.get(GameMap.VILLAGE).add(new Animal_Rabbit(gp, 15 * GameConstant.TILE_SIZE, 35 * GameConstant.TILE_SIZE));
        gp.animal.get(GameMap.VILLAGE).add(new Animal_Rabbit(gp, 35 * GameConstant.TILE_SIZE, 12 * GameConstant.TILE_SIZE));
    }

    public void setTeleport() {
        gp.eHandler.addEvent(GameMap.VILLAGE, new Event(54, 98, EntityDirection.DOWN) {
            @Override
            public void triggerEvent() {
                gp.player.teleport(GameMap.OPEN_WORLD, 12, 2);
            }
        });

        gp.eHandler.addEvent(GameMap.OPEN_WORLD, new Event(12, 2, EntityDirection.UP) {
            @Override
            public void triggerEvent() {
                gp.player.teleport(GameMap.VILLAGE, 54, 98);
            }
        });
    }

    public void setInteractiveTile() {
//        gp.iTile.get(GameMap.OPEN_WORLD).add(new IT_DryTree(gp, (25), 30));
        gp.build.get(GameMap.OPEN_WORLD).add(new IT_DungeonEntry(gp, 46, 65));

        gp.build.get(GameMap.DUNGEON).add(new IT_HouseGate(gp, 43, 18));
        gp.build.get(GameMap.DUNGEON).add(new IT_DungeonExit(gp, 23, 42));

        setInteractiveTileTree();
    }

    private MON_RedSlime setRedSlimeMonster(GamePanel gp, int col, int row, GameMap gameMap) {
        return new MON_RedSlime(gp, col * GameConstant.TILE_SIZE, row * GameConstant.TILE_SIZE, gameMap);
    }

    public void setInteractiveTileTree() {
        // Initialize prototype once
        IT_DryTree.initPrototype(gp);

        // Optionally, create a pool of pre-instantiated trees
        EntityPool<IT_DryTree> dryTreePool = new EntityPool<>(
                () -> IT_DryTree.cloneFromPrototype(gp, 0, 0), 10);

        int[][] coordinates = {
                {33, 54}, {31, 59}, {54, 58}, {52, 86}, {70, 62},
                {6, 45}, {25, 34}, {25, 35}, {13, 59}, {36, 46}
        };

        for (int[] c : coordinates) {
            IT_DryTree tree = dryTreePool.acquire();
            tree.setWorldX(GameConstant.TILE_SIZE * c[0]);
            tree.setWorldY(GameConstant.TILE_SIZE * c[1]);
            gp.iTile.get(GameMap.VILLAGE).add(tree);
        }

        IT_DryTree tree = dryTreePool.acquire();
        tree.setWorldX(GameConstant.TILE_SIZE * 8);
        tree.setWorldY(GameConstant.TILE_SIZE * 10);
        gp.iTile.get(GameMap.OPEN_WORLD).add(tree);
    }

}
