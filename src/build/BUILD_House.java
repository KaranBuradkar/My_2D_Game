package src.build;

import src.entity.Entity;
import src.main.Event;
import src.main.GamePanel;
import src.utilz.Constants;
import src.utilz.EntityDirection;
import src.utilz.ResPath;

public class BUILD_House extends Entity{

    public BUILD_House(GamePanel gp) {
        super(gp);
        
        collision = true;
        scaledTimes = 4;
        entityWidth = 64 * scaledTimes;
        entityHeight = 64 * scaledTimes;

        name = "house";
        down1 = setUp(ResPath.Build.prePath + "house001Red", entityWidth, entityHeight);

        solidArea.x = 6 * scaledTimes;
        solidArea.y = 30 * scaledTimes;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 50 * scaledTimes;
        solidArea.height = 24 * scaledTimes;

        gp.eHandler.addEvent(createEvent());
    }

    private Event createEvent() {
        return new Event(17, 14, Constants.WORLD_MAP, EntityDirection.UP) {
            @Override
            protected void triggerEvent() {
                gp.player.teleport(Constants.DUNGEON_MAP, 43, 16);
            }
        };
    }

}
