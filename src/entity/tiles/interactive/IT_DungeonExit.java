package src.entity.tiles.interactive;

import src.main.Event;
import src.main.GamePanel;
import src.utilz.Constants;
import src.utilz.enums.EntityDirection;
import src.utilz.GameSpritePath;
import src.utilz.enums.GameMap;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class IT_DungeonExit extends InteractiveTile {
    public IT_DungeonExit(GamePanel gp, int col, int row) {
        super(gp, col, row);
        this.gp = gp;

        this.worldX = gp.tileSize * col;
        this.worldY = gp.tileSize * row;
        entityWidth = gp.tileSize;
        entityHeight = gp.tileSize;

        BufferedImage down1 = uTool.setUp(GameSpritePath.iTile.prePath + "dungeonGate", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1});

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        gp.eHandler.addEvent(GameMap.DUNGEON, createEvent());
    }

    private Event createEvent() {
        return new Event(worldX/gp.tileSize, worldY/gp.tileSize, EntityDirection.DOWN) {
            @Override
            protected void triggerEvent() {
                gp.player.teleport(GameMap.OPEN_WORLD, 46, 65);
            }
        };
    }
}
