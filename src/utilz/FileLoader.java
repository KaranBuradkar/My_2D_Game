package src.resource;

import src.utilz.CustomLogging;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FileLoader {

    private final CustomLogging log = CustomLogging.instance(this.getClass().getName());
    private static FileLoader fileLoader = null;

    private FileLoader() {}

    public static FileLoader instance() {
        if (fileLoader != null) return fileLoader;

        fileLoader = new FileLoader();
        return fileLoader;
    }

    public LinkedList<String> readTxtFile(String filePath) {

        LinkedList<String> lines = new LinkedList<>();
        try {
            InputStream fileStream = FileLoader.class.getResourceAsStream(filePath);
            if (fileStream == null) {
                log.error("File not found at "+filePath);
                return lines;
            }
            BufferedReader lineReader = new BufferedReader(new InputStreamReader(fileStream));

            while (true) {
                String line = lineReader.readLine();
                if (line == null) {
                    return lines;
                }
                if (line.isBlank()) {
                    return lines;
                }
                lines.add(line);
            }

        } catch (IOException e) {
            log.error("File is not read at "+filePath);
            log.error(e.getMessage());
        }
        return lines;
    }

    public int[][] readMapFile(String filePath) {

        LinkedList<String> lines = readTxtFile(filePath);
        String[] tileNum = lines.get(0).trim().split(" ");

        int[][] map = new int[tileNum.length][lines.size()];

        for (int i=0; i < map.length; i++) {

            tileNum = lines.remove(0).trim().split(" ");

            for (int col = 0; col < tileNum.length; col++) {
                String trim = tileNum[col].trim();
                if (trim.isBlank()) {
                    log.warn("Map is in consistent at col "+col+" | row "+i);
                    continue;
                }

                int tileIndex = Integer.parseInt(trim);
                map[col][i] = tileIndex;
            }
        }
        return map;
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
                if (i < collision.length) {
                    collision[i] = !line.trim().equalsIgnoreCase("false");
                }
                i++;
            }

        }  catch (IOException e) {
            log.error("Error reading tile data file: " + filePath);
        }

        return collision;
    }
}
