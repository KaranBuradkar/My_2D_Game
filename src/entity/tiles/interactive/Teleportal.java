package src.entity.tiles.interactive;

import src.events.Event;
import src.main.GamePanel;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.GameMap;

import static src.utilz.GameConstant.TILE_SIZE;

public class Teleportal extends InteractiveTile {

    public Teleportal(GamePanel gp, int col, int row) {
        super(gp, col, row);

        collision = false;
        scaledSize = 1;

        solidArea.x = 0;
        solidArea.y = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = TILE_SIZE * scaledSize;
        solidArea.height = TILE_SIZE * scaledSize;

        gp.eHandler.addEvent(GameMap.VILLAGE, createTeleportEvent());
    }

    private Event createTeleportEvent() {
        return new Event(54, 98, EntityDirection.DOWN) {
            @Override
            public void triggerEvent() {
                gp.player.teleport(GameMap.OPEN_WORLD, 43, 16);
            }
        };
    }
}
