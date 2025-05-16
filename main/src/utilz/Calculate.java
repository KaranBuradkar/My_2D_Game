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
}
