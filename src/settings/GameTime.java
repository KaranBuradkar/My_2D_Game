package src.settings;

import src.utilz.GameConstant;
import src.utilz.enums.GameTimeSate;
import src.main.GamePanel;

public class GameTime {

    private int loopFrameCounter = 0;

    private int gameTime = 0;
    private GameTimeSate sate = GameTimeSate.MORNING;

    public GameTime(GamePanel gp) {}

    public void update() {

        loopFrameCounter++;
        if (loopFrameCounter >= GameConstant.FPS){
            loopFrameCounter = 0;

            gameTime++;
            if (gameTime < sate.endTime()) {
                return;
            }

            this.sate = sate.nextState();
            if (gameTime >= GameConstant.DAY_SEC) {
                gameTime = 0;
            }
        }
    }

    public int getGameTime() {
        return gameTime;
    }

    public boolean isMorning() {
        return this.sate.equals(GameTimeSate.MORNING);
    }

    public boolean isMidday() {
        return this.sate.equals(GameTimeSate.MIDDAY);
    }

    public boolean isEvening() {
        return this.sate.equals(GameTimeSate.EVENING);
    }

    public boolean isNight() {
        return this.sate.equals(GameTimeSate.NIGHT);
    }

    public GameTimeSate getState() {
        return sate;
    }

    public String getRealTime() {
        // each minute is 2 hrs
        int hours = gameTime / 30;
        int minutes = gameTime % 30;
        String hr = (hours < 10) ? "0"+hours : ""+hours;
        String min = (minutes < 10) ? "0"+minutes : ""+minutes;

        if (hours >= 12) return hr +" : "+min+" PM";
        return hr +" : "+min+" AM";
    }
}
