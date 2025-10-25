package src.utilz;

public final class Calculate {
    public static int getPossibleCol(int screenWidth) {
        return (screenWidth - Constants.EXTRA_X*2) / Constants.tileSize;
    }
    public static int getPossibleRow(int screenHeight) {
        return (screenHeight - Constants.EXTRA_Y*2) / Constants.tileSize;
    }
}
