package main.src.main;

import main.src.monster.MON_RedSlime;
import main.src.npc.NPC_OldMan;
import main.src.object.OBJ_CraftTable;
import main.src.tiles_interactive.IT_DryTree;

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

    public void setBuild() {}

    public void setNPC() {
        int mapNum = 0;
        gp.npc[mapNum][0] = new NPC_OldMan(gp);
        gp.npc[mapNum][0].worldX = gp.tileSize * 30;
        gp.npc[mapNum][0].worldY = gp.tileSize * 33;
    }

    public void setMonster() {
        int mapNum = 0, i = 0; 
        gp.monster[mapNum][i] = new MON_RedSlime(gp);
        gp.monster[mapNum][i].worldX = 35 * gp.tileSize;
        gp.monster[mapNum][i].worldY = 20 * gp.tileSize;

        i++;
        gp.monster[mapNum][i] = new MON_RedSlime(gp);
        gp.monster[mapNum][i].worldX = 35 * gp.tileSize;
        gp.monster[mapNum][i].worldY = 21 * gp.tileSize;

        i++;
        gp.monster[mapNum][i] = new MON_RedSlime(gp);
        gp.monster[mapNum][i].worldX = 39 * gp.tileSize;
        gp.monster[mapNum][i].worldY = 30 * gp.tileSize;
    }
    public MON_RedSlime getRedSlimeMonster(int i) {
        MON_RedSlime entity = new MON_RedSlime(gp);
        entity.worldX = (40+i) * gp.tileSize;
        entity.worldY = (21+i) * gp.tileSize;
        return entity;
    }

    public void setAnimal() {}

    public void setInteractiveTile() {
        int i =0, mapNum = 0; 
        
        for(i = 0; i < gp.iTile[mapNum].length; i++) {
            gp.iTile[mapNum][i] = new IT_DryTree(gp, (25+i), 30);
        }
    }
}
