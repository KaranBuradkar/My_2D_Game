package src.strategy.wanderStrategy;

import src.main.GamePanel;

public class RandomWalkStrategy implements WanderStrategy {

    @Override
    public int[] getNextWanderTarget(GamePanel gp, int startCol, int startRow) {
        int direction = gp.random.nextInt(4); // 0=up, 1=down, 2=left, 3=right
        int targetCol = startCol;
        int targetRow = startRow;

        switch (direction) {
            case 0: targetRow--; break; // Up
            case 1: targetRow++; break; // Down
            case 2: targetCol--; break; // Left
            case 3: targetCol++; break; // Right
        }

        // Simple validity check (can be improved to check collision)
        if (targetCol < 0 || targetCol >= gp.worldMap.getMaxCol(gp.currentMap()) || targetRow < 0 || targetRow >= gp.worldMap.getMaxRow(gp.currentMap())) {
            return new int[]{startCol, startRow}; // Invalid move, stay put
        }

        return new int[]{targetCol, targetRow};
    }
}