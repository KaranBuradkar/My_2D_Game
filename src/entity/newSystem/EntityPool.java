package src.entity.newSystem;

import java.util.LinkedList;
import java.util.Queue;
import java.util.function.Supplier;

public class EntityPool<T> {
    private final Queue<T> pool = new LinkedList<>();
    private final Supplier<T> creator;

    public EntityPool(Supplier<T> creator, int preloadCount) {
        this.creator = creator;
        for (int i = 0; i < preloadCount; i++) {
            pool.add(creator.get());
        }
    }

    public T acquire() {
        return pool.isEmpty() ? creator.get() : pool.poll();
    }

    public void release(T obj) {
        pool.offer(obj);
    }
}
