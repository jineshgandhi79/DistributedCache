# Distributed Cache - Low Level Design

## Class Diagram

```mermaid
classDiagram
    class CacheEviction {
        <<interface>>
        +get(int key): int
        +put(int key, int value): void
        +getAll(): List<Pair>
    }

    class CacheServer {
        <<interface>>
        +get(int key): int
        +put(int key, int value): void
        +getAll(): List<Pair>
    }

    class LRUCache {
        -capacity: int
        -map: HashMap<Integer, Node>
        -head: Node
        -tail: Node
        +LRUCache(int capacity)
        +get(int key): int
        +put(int key, int value): void
        +getAll(): List<Pair>
        -remove(Node node): void
        -insertAtHead(Node node): void
    }

    class Node {
        -key: int
        -value: int
        -prev: Node
        -next: Node
        +Node(int key, int value)
    }

    class Pair {
        +key: int
        +value: int
        +Pair(int key, int value)
    }

    class Server1 {
        -cache: CacheEviction
        +Server1()
        +get(int key): int
        +put(int key, int value): void
        +getAll(): List<Pair>
    }

    class Server2 {
        -cache: CacheEviction
        +Server2()
        +get(int key): int
        +put(int key, int value): void
        +getAll(): List<Pair>
    }

    class Server3 {
        -cache: CacheEviction
        +Server3()
        +get(int key): int
        +put(int key, int value): void
        +getAll(): List<Pair>
    }

    class ServerManager {
        -caches: List<CacheServer>
        +ServerManager()
        +get(int key): int
        +put(int key, int value): void
        +addServer(CacheServer server): void
        +removeServer(CacheServer server): void
        -resize(): void
    }

    class Main {
        +main(String[] args): void
    }

    CacheEviction <|.. LRUCache : implements
    CacheServer <|.. Server1 : implements
    CacheServer <|.. Server2 : implements
    CacheServer <|.. Server3 : implements
    LRUCache *-- Node : contains
    Server1 *-- CacheEviction : has
    Server2 *-- CacheEviction : has
    Server3 *-- CacheEviction : has
    ServerManager o-- CacheServer : manages
    Main --> ServerManager : uses
    LRUCache --> Pair : returns
    ServerManager --> Pair : uses
```