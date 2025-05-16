package main.src.entity;

import java.util.ArrayList;

import main.src.main.GamePanel;
import main.src.object.OBJ_Null;

public class Inventory extends Entity{

    private ArrayList<Entity> storage;
    private static int capacity = 20;

    public Inventory(GamePanel gp) {
        super(gp);
        storage = new ArrayList<>();
    }
    public Inventory(GamePanel gp, int capacity) {
        super(gp);
        Inventory.capacity = capacity;
        storage = new ArrayList<>();
    }

    public void addItem(Entity item) {
        if(storage.size() < capacity) {

            storage.add(item);
            gp.ui.addMessage("Item "+item.name+" added successfully.");

        } else {
            gp.ui.addMessage("Inventory is full..!!");
        }
    }
    public void useItem(Entity item) {
        storage.remove(item);
    }
    public Entity getItem(int index) {
        if(index < storage.size()) return storage.get(index);
        else return new OBJ_Null(gp);
    }
    public int getCapacity() {
        return storage.size();
    }
    public int getOccupiedSpace() {
        return storage.size();
    }
    public boolean isAvailableSpace() {
        return (storage.size() < capacity);
    }
    public boolean isItemAvailable(Entity item) {
        return storage.contains(item);
    }
    public ArrayList<Entity> getStorage() {
        return storage;
    }
}
