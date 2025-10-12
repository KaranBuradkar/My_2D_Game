package src.main;

import src.build.BUILD_House;
import src.entity.Entity;
import src.monster.MON_NewSlime;
import src.tiles_interactive.IT_DungeonEntry;
import src.tiles_interactive.IT_DungeonExit;
import src.tiles_interactive.IT_HouseGate;
import src.monster.MON_RedSlime;
import src.npc.NPC_OldMan;
import src.object.OBJ_CraftTable;
import src.tiles_interactive.IT_DryTree;

public class AssetSetter {
    
    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject() {
        int mapNum = 0;
        gp.obj[mapNum][0] = new OBJ_CraftTable(gp);
        gp.obj[mapNum][0].worldX = gp.tileSize * 33;
        gp.obj[mapNum][0].worldY = gp.tileSize * 33;
    }

    public void setBuild() {
        int mapNum = 0;
        gp.build[mapNum][0] = new BUILD_House(gp);
        gp.build[mapNum][0].worldX = gp.tileSize * 15;
        gp.build[mapNum][0].worldY = gp.tileSize * 10;
    }

    public void setNPC() {
        int mapNum = 0;
        gp.npc[mapNum][0] = new NPC_OldMan(gp);
        gp.npc[mapNum][0].worldX = gp.tileSize * 30;
        gp.npc[mapNum][0].worldY = gp.tileSize * 33;
    }

    public void setMonster() {
        int mapNum = 0, i = 0; 
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 35, 20);

        i++;
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 35, 21);

        i++;
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 39, 30);

        mapNum = 1;
        i = 0;
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 20, 30); i++;
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 22, 22); i++;
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 10, 35); i++;
        gp.monster[mapNum][i] = new MON_NewSlime(gp, 33, 33); i++;
        gp.monster[mapNum][i] = setRedSlimeMonster(gp, 11, 40);

    }

    public void setAnimal() {}

    public void setInteractiveTile() {
        int i =0, mapNum = 0; 
        
        for(i = 0; i < gp.iTile[mapNum].length; i++) {
            gp.iTile[mapNum][i] = new IT_DryTree(gp, (25+i), 30);
        }

        gp.build[mapNum][++i] = new IT_DungeonEntry(gp, 46, 64);

        mapNum = 1;
        i = 0;
        gp.build[mapNum][i] = new IT_HouseGate(gp, 43, 18);
        gp.build[mapNum][++i] = new IT_DungeonExit(gp, 23, 42);
    }

    private MON_RedSlime setRedSlimeMonster(GamePanel gp, int col, int row) {
        return new MON_RedSlime(gp, col * gp.tileSize, row * gp.tileSize);
    }

    public Entity getRedSlimeMonster(int i) {
        return new MON_RedSlime(gp, (40 + i) * gp.tileSize, (21 + i) * gp.tileSize);
    }
}
