package src.main;

import src.settings.GameTime;
import src.system.GameSystemManager;
import src.utilz.GameConstant;

public class GameLoop implements Runnable {

    private boolean loop = true;

    private final GameSystemManager gameSystemManager;
    private final GameTime gameTime;
    private final GamePanel gp;

    public GameLoop(
            GameSystemManager gameSystemManager,
            GameTime gameTime,
            GamePanel gp
    ) {
        this.gameSystemManager = gameSystemManager;
        this.gameTime = gameTime;
        this.gp = gp;
    }

    @Override
    public void run() {

        double drawInterval = (double) 1000000000 / GameConstant.FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while (loop) {

            if (gp.isPlayState()) {
                gameTime.update();
            }

            gp.update();

            gp.repaint();

//            gameSystemManager.update();
//
//            gameSystemManager.render();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime / 1000000;

                if (remainingTime < 0) {
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime = nextDrawTime + drawInterval;
            } catch (InterruptedException e) {
//                CustomLogging.instance(getClass().getPackageName()).error("Game run error :" + e.getMessage());
            }
        }
    }

    public boolean isLoop() {
        return loop;
    }

    public void setLoop(boolean loop) {
        this.loop = loop;
    }
}
