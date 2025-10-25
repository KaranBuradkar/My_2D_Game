package src.strategy.wanderStrategy;

import src.main.GamePanel;

// An array holding the [col, row] of the target destination
public interface WanderStrategy {
    /**
     * Calculates the next wandering destination for an entity.
     * @param gp GamePanel for accessing map data and random generator.
     * @param startCol The current column of the entity.
     * @param startRow The current row of the entity.
     * @return An integer array containing the [targetCol, targetRow].
     */
    int[] getNextWanderTarget(GamePanel gp, int startCol, int startRow);
}
