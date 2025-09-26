package main.src.utilz;

public final class Calculate {

    // UTILZ
    public static int getMaxInt(int... arr) {
        int max = arr[0];
        for(int i : arr) {
            if(i > max) max = i;
        }
        return max;
    }
    public static int getMinInt(int... arr) {
        int min = arr[0];
        for(int i : arr) {
            if(i < min) min = i;
        }
        return min;
    }
    public static int getPossibleCol(int screenWidth) {
        return (screenWidth - Constants.EXTRA_X*2) / Constants.tileSize;
    }
    public static int getPossibleRow(int screenHeight) {
        return (screenHeight - Constants.EXTRA_Y*2) / Constants.tileSize;
    }
}
