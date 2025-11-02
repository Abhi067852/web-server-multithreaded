
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        SingleThreadedServer singleThreadedServer = new SingleThreadedServer();

        try{
            singleThreadedServer.run();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }

    }
}