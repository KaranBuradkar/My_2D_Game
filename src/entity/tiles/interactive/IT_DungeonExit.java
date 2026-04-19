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

public class IT_DungeonExit extends InteractiveTile {
    public IT_DungeonExit(GamePanel gp, int col, int row) {
        super(gp, col, row);

        this.worldX = GameConstant.TILE_SIZE * col;
        this.worldY = GameConstant.TILE_SIZE * row;
        entityWidth = GameConstant.TILE_SIZE;
        entityHeight = GameConstant.TILE_SIZE;

        BufferedImage down1 = uTool.setUp(SpritePath.iTile.prePath + "dungeonGate", entityWidth, entityHeight);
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
        return new Event(worldX/GameConstant.TILE_SIZE, worldY/GameConstant.TILE_SIZE, EntityDirection.DOWN) {
            @Override
            public void triggerEvent() {
                gp.player.teleport(GameMap.OPEN_WORLD, 46, 65);
            }
        };
    }
}
