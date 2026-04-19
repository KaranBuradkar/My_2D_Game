package src.entity.tiles.interactive;

import src.events.Event;
import src.resource.paths.SpritePath;
import src.system.EventHandler;
import src.main.GamePanel;
import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.GameMap;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class IT_DungeonEntry extends InteractiveTile {

    public IT_DungeonEntry(GamePanel gp, int col, int row) {
        super(gp, col, row);

        this.worldX = GameConstant.TILE_SIZE * col;
        this.worldY = GameConstant.TILE_SIZE * row;
        entityWidth = GameConstant.TILE_SIZE;
        entityHeight = GameConstant.TILE_SIZE;

        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{
                uTool.setUp(
                        SpritePath.iTile.prePath + "dungeonEntry",
                        entityWidth, entityHeight)
        });

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        gp.eHandler.addEvent(GameMap.OPEN_WORLD, createEvent());
    }

    private Event createEvent() {
        return new Event(worldX/GameConstant.TILE_SIZE,
                worldY/GameConstant.TILE_SIZE, EntityDirection.UP) {
            @Override
            public void triggerEvent() {
                gp.player.teleport(GameMap.DUNGEON, 23, 42);
            }
        };
    }
}
