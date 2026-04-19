package src.utilz.enums;

import src.utilz.GameConstant;

public enum GameTimeSate {
    MORNING, MIDDAY, EVENING, NIGHT;

    public int endTime(GameTimeSate gameTime) {
        return switch (gameTime) {
            case MORNING -> GameConstant.morning;
            case MIDDAY -> GameConstant.midday;
            case EVENING -> GameConstant.evening;
            case NIGHT -> GameConstant.night;
        };
    }

    public int endTime() {
        return switch (this) {
            case MORNING -> GameConstant.morning;
            case MIDDAY -> GameConstant.midday;
            case EVENING -> GameConstant.evening;
            case NIGHT -> GameConstant.night;
        };
    }

    /**
     * Returns the next state in the day cycle.
     * Loops from NIGHT back to MORNING.
     */
    public GameTimeSate nextState() {
        return switch (this) {
            case MORNING -> MIDDAY;
            case MIDDAY -> EVENING;
            case EVENING -> NIGHT;
            case NIGHT -> MORNING; // This handles the loop back to the start
        };
    }
}
