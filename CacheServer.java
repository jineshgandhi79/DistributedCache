import java.util.List;

public interface CacheServer {
    int get(int key);
    void put(int key,int value);
    List<Pair> getAll();
}