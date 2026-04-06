import java.util.ArrayList;
import java.util.List;

public class ServerManager {
    List<CacheServer> caches;

    ServerManager() {
        this.caches = new ArrayList<>();
        caches.add(new Server1());
        caches.add(new Server2());
        caches.add(new Server3());
    }

    public int get(int key) {
        CacheServer server = caches.get(key % caches.size());
        return server.get(key);
    }

    public void put(int key,int value) {
        CacheServer server = caches.get(key % caches.size());
        server.put(key,value);
    }

    private void resize() {
        ArrayList<Pair> list = new ArrayList<>();
        for(CacheServer server : caches) {
            list.addAll(server.getAll());
        }
        for(Pair pair : list) {
            put(pair.key,pair.value);
        }
    }

    public void addServer(CacheServer server) {
        caches.add(server);
        resize();
    }

    public void removeServer(CacheServer server) {
        caches.remove(server);
        resize();
    }
}
