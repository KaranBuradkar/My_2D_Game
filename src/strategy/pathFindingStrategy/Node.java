package src.strategy.pathFindingStrategy;

import java.util.Objects;

public class Node implements Comparable<Node>{

    public int row, col;

    // Costs for A* algorithm
    public double g; // Cost from start to this node
    public double h; // Heuristic: estimated cost from this node to end
    public double f; // Total cost: g + h

    // To reconstruct the path
    public Node parent;

    // Is this node an obstacle?
    public boolean isWall = false;
    public boolean isObstacle;

    public Node(int col, int row) {
        this.row = row;
        this.col = col;
        reset();
    }

    public void reset() {
        this.parent = null;
        this.g = Double.POSITIVE_INFINITY;
        this.h = 0;
        this.f = Double.POSITIVE_INFINITY;
        this.isObstacle = false; // Reset this too
    }

    // This allows us to use a PriorityQueue to easily get the node with the lowest F cost
    @Override
    public int compareTo(Node other) {
        return Double.compare(this.f, other.f);
    }

    // Override equals and hashCode to properly use Sets
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return row == node.row && col == node.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        return "(" + row + "," + col + ")";
    }
}
