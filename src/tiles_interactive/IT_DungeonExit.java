package src.tiles_interactive;

import src.main.Event;
import src.main.GamePanel;
import src.utilz.Constants;
import src.utilz.EntityDirection;
import src.utilz.ResPath;

public class IT_DungeonExit extends InteractiveTile {
    public IT_DungeonExit(GamePanel gp, int col, int row) {
        super(gp, col, row);
        this.gp = gp;

        this.worldX = gp.tileSize * col;
        this.worldY = gp.tileSize * row;
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        down1 = setUp(ResPath.iTile.prePath + "dungeonGate", entityWidth, entityHeight);

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        gp.eHandler.addEvent(createEvent());
    }

    private Event createEvent() {
        return new Event(worldX/gp.tileSize, worldY/gp.tileSize, Constants.DUNGEON_MAP, EntityDirection.DOWN) {
            @Override
            protected void triggerEvent() {
                gp.player.teleport(Constants.WORLD_MAP, 46, 65);
            }
        };
    }
}
