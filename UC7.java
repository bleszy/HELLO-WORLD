public class UC7 {
  
    public static void main(String[] args) {

        // Check for no arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Use String.join to concatenate names
            String names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        }
    }
}

