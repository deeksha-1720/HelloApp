public class HelloApp {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Print greeting for each argument
        for (String arg : args) {
            System.out.println("Hello, " + arg + "!");
        }
    }
}