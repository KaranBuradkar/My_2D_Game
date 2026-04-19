package src.entity.build;

import src.entity.Entity;
import src.events.Event;
import src.resource.paths.SpritePath;
import src.system.EventHandler;
import src.main.GamePanel;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.GameMap;

import java.awt.image.BufferedImage;
import java.util.EnumMap;

public class BUILD_House extends Entity{

    public BUILD_House(GamePanel gp, int worldX, int worldY) {
        super(gp);
        this.worldX = worldX;
        this.worldY = worldY;
        
        collision = true;
        scaledSize = 4;
        entityWidth = 64 * scaledSize;
        entityHeight = 64 * scaledSize;

        name = "house";
        BufferedImage down1 = uTool.setUp(SpritePath.Build.prePath + "house001Red", entityWidth, entityHeight);
        animations = new EnumMap<>(EntityDirection.class);
        animations.put(EntityDirection.DOWN, new BufferedImage[]{down1});

        solidArea.x = 6 * scaledSize;
        solidArea.y = 30 * scaledSize;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 50 * scaledSize;
        solidArea.height = 24 * scaledSize;

        gp.eHandler.addEvent(GameMap.OPEN_WORLD, createEvent());
    }

    private Event createEvent() {
        return new Event(17, 14, EntityDirection.UP) {
            @Override
            public void triggerEvent() {
                gp.player.teleport(GameMap.DUNGEON, 43, 16);
            }
        };
    }

}
