package main.src.ai;

public class Node {

    Node parent;
    public int col;
    public int row;
    public int gCost;
    public int hCost;
    public int fCost;
    boolean solid;
    boolean checked;
    boolean open;

    public Node(int col, int row) {
        this.col = col;
        this.row = row;
    }
}
