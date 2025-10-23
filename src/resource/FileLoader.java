package src.resource;

import src.utilz.CustomLogging;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class FileLoader {

    private final CustomLogging log = CustomLogging.instance(this.getClass().getName());
    private static FileLoader fileLoader = null;

    private FileLoader() {}

    public static FileLoader instance() {
        if (fileLoader != null) return fileLoader;

        fileLoader = new FileLoader();
        return fileLoader;
    }

    public boolean[] readCollisionFile(String filePath, int tileCount) {
        boolean[] collision = new boolean[tileCount];

        InputStream is = getClass().getResourceAsStream(filePath);
        if(is == null) {
            log.error("Collision file not found with "+filePath);
            return collision;
        }
        BufferedReader br = new BufferedReader(new InputStreamReader(is));

        // GETTING TILE NAMES AND COLLISION INFO FROM THE FILE
        String line;
        int i = 0;
        try {
            while ((line = br.readLine()) != null) {
                collision[i] = !line.trim().equalsIgnoreCase("false");
                i++;
            }

        }  catch (IOException e) {
            log.error("Error reading tile data file: " + filePath);
        }

        return collision;
    }
}
