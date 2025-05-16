package main.src.build;

import main.src.entity.Entity;
import main.src.main.GamePanel;

public class BUILD_Town extends Entity{
    
    public BUILD_Town(GamePanel gp) {
        super(gp);

        collision = true;
        scaledTimes = 5;
        entityWidth = 77*3;
        entityHeight = 70*3;

        name = "Town";
        down1 = setUp("/main/res/build/town/1stTown", entityWidth, entityHeight);

        solidArea.x = (5)*3;
        solidArea.y = (16)*3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = (67)*3;
        solidArea.height = (50)*3;
    } 

}
