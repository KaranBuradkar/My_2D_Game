package src.strategy.wanderStrategy;

import src.main.GamePanel;
import java.util.ArrayList;
import java.util.List;

public class KnightWanderStrategy implements WanderStrategy {

    @Override
    public int[] getNextWanderTarget(GamePanel gp, int startCol, int startRow) {
        // The 8 possible moves for a knight (delta Column, delta Row)
        int[][] knightMoves = {
                {2, 4}, {2, -4}, {-2, 4}, {-2, -4},
                {4, 2}, {4, -2}, {-4, 2}, {-4, -2}
        };

        List<int[]> validMoves = new ArrayList<>();

        // Check each of the 8 moves for validity
        for (int[] move : knightMoves) {
            int checkCol = startCol + move[0];
            int checkRow = startRow + move[1];

            // Check if the move is within map boundaries and not a solid world
            if (checkCol >= 0 && checkCol < gp.worldMap.getMaxCol(gp.currentMap()) && checkRow >= 0 && checkRow < gp.worldMap.getMaxRow(gp.currentMap())) {
                int tileNum = gp.worldMap.getAllMaps().get(gp.currentMap())[checkCol][checkRow];
                if (!gp.tileM.getTile().get(gp.currentMap())[tileNum].collision()) {
                    validMoves.add(new int[]{checkCol, checkRow});
                }
            }
        }

        // If valid moves exist, pick one randomly; otherwise, stay put
        if (!validMoves.isEmpty()) {
            return validMoves.get(gp.random.nextInt(validMoves.size()));
        } else {
            return new int[]{startCol, startRow}; // Cannot move, target is current location
        }
    }
}
