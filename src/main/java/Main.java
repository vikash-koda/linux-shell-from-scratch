import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("$ ");
            while (scanner.hasNextLine()) {
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    // Just press Enter → print prompt again
                    System.out.print("$ ");
                    continue;
                }

                // Split into command + the rest (arguments)
                String[] parts = input.split(" ", 2);
                String command = parts[0];
                String argument = parts[1];

                switch (command) {
                    case "exit" -> System.exit(0);

                    case "echo" -> {
                        if (parts.length > 1) {
                            // Print whatever comes after "echo "
                            System.out.println(parts[1]);
                        } else {
                            // "echo" with no args → print empty line
                            System.out.println();
                        }
                    }
                    case "type" -> {
                        if(argument.equals("echo")||argument.equals("type")||argument.equals("exit")){
                            System.out.println(argument+" is a shell builtin");
                        }else{
                            System.out.println(argument+": not found");
                        }
                    }

                    default -> System.err.printf("%s: command not found%n", command);
                }

                System.out.print("$ ");
            }
        }
    }
}
