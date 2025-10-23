package src.utilz.enums;

import src.utilz.Constants;

public enum GameTimeSate {
    MORNING, MIDDAY, EVENING, NIGHT;

    public int endTime(GameTimeSate gameTime) {
        return switch (gameTime) {
            case MORNING -> Constants.morning;
            case MIDDAY -> Constants.midday;
            case EVENING -> Constants.evening;
            case NIGHT -> Constants.night;
        };
    }

    public int endTime() {
        return switch (this) {
            case MORNING -> Constants.morning;
            case MIDDAY -> Constants.midday;
            case EVENING -> Constants.evening;
            case NIGHT -> Constants.night;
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
