public class Main {
    public static void main(String[] args) {
        ServerManager manager = new ServerManager();
        manager.put(2, 5);
        manager.put(1,3);
        System.out.println(manager.get(2));
        System.out.println(manager.get(20));
    }
}
