import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Struct;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    private static final String[] BUILTINS  = {"echo","type","exit"};
    private static boolean isBuiltin(String command){
        for(String built:BUILTINS){
            if(built.equals(command)){
                return true;
            }
        }
        return false;
    }
    private static String findExecutableInPath(String command){
        String pathEnv = System.getenv("PATH");
        if(pathEnv == null || pathEnv.isEmpty()){
            return null;
        }
        String[] dirs = pathEnv.split(File.pathSeparator);
        for (String dir:dirs){
            if(dir.isEmpty()){
                dir = ".";
            }
            File file = new File(dir,command);
            if(file.exists() && file.isFile() && file.canExecute()){
                return file.getPath();
            }
        }
        return null;
    }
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
                String argument = (parts.length > 1) ? parts[1] : null;
                switch (command) {
                    case "exit" -> System.exit(0);

                    case "echo" -> {
                        if (argument!=null) {
                            // Print whatever comes after "echo "
                            System.out.println(argument);
                        } else {
                            // "echo" with no args → print empty line
                            System.out.println();
                        }
                    }
                    case "type" -> {
                        if(argument==null){
                            System.out.println("type: missing operand");
                        }
                        else if(isBuiltin(argument)){
                            System.out.println(argument+" is a shell builtin");
                        }
                        else{
                            String fullPath = findExecutableInPath(argument);
                            if (fullPath!=null){
                                System.out.println(argument+" is "+fullPath);
                            }else {
                                System.out.println(argument+": not found");
                            }
                        }
                    }

                    default -> System.err.printf("%s: command not found%n", command);
                }

                System.out.print("$ ");
            }
        }
    }
}
