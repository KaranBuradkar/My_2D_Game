package src.tiles_interactive;

import src.main.Event;
import src.main.GamePanel;
import src.utilz.Constants;
import src.utilz.EntityDirection;
import src.utilz.ResPath;

public class IT_DungeonEntry extends InteractiveTile {
    public IT_DungeonEntry(GamePanel gp, int col, int row) {
        super(gp, col, row);
        this.gp = gp;

        this.worldX = gp.tileSize * col;
        this.worldY = gp.tileSize * row;
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        down1 = setUp(ResPath.iTile.prePath + "dungeonEntry", entityWidth, entityHeight);

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        gp.eHandler.addEvent(createEvent());
    }

    private Event createEvent() {
        return new Event(worldX/gp.tileSize, worldY/gp.tileSize, Constants.WORLD_MAP, EntityDirection.UP) {
            @Override
            protected void triggerEvent() {
                gp.player.teleport(Constants.DUNGEON_MAP, 23, 42);
            }
        };
    }
}
