package app;

import java.nio.file.Paths;

public class Main {

    private static final String BASE_PATH = "files/";

    public static void main(String[] args) {
        FileHandler handler = new FileHandler();
        String newFileName = "myfile.txt";
        String content = "Super information.";
        String path = BASE_PATH + newFileName;

        try {
            getOutput("Created " + handler.createFile(path));
        } catch (RuntimeException ex) {
            getOutput(ex.getMessage());
        }

        try {
            getOutput("Recorded in " + handler.writeToFile(Paths.get(path), content));
            getOutput("CONTENT: " + handler.readFromFile(path));
        } catch (RuntimeException ex) {
            getOutput(ex.getMessage());
        }
    }

    private static void getOutput(String output) {
        System.out.println(output);
    }
}


