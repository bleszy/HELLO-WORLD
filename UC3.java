public class UC3 {
    public static void main(String[] args) {
        
        // Check if a name argument is provided
        String name;
        
        if (args.length > 0) {
            name = args[0];  // Use provided name
        } else {
            name = "World";  // Default value
        }
        
        // Display the greeting
        System.out.println("Hello, " + name + "!");
    }
}

