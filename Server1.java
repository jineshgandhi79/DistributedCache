import java.util.List;

public class Server1 implements CacheServer {
    CacheEviction cache;

    public Server1() {
        this.cache = new LRUCache(1000);
    }

    @Override
    public int get(int key) {
        return cache.get(key);
    }

    @Override
    public void put(int key, int value) {
        cache.put(key, value);    
    }

    @Override
    public List<Pair> getAll() {
        return cache.getAll();
    }
    
}