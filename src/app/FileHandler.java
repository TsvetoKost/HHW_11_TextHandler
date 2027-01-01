package app;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandler {

    public Path createFile(String path) {
        Path newFile;
        try {
            newFile = Files.createFile(Path.of(path));
        } catch (FileAlreadyExistsException e) {
            throw new RuntimeException("File already exists!", e);
        } catch (IOException e) {
            throw new RuntimeException("Something wrong " + e.getMessage(), e);
        }
        return newFile;
    }

    public Path writeToFile(Path path, String content) {
        try {
            Files.writeString(path, content);
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
        return path;
    }

    public String readFromFile(String path) {
        try {
            return Files.readString(Path.of(path));
        } catch (IOException e) {
            throw new RuntimeException("Something wrong " + e.getMessage(), e);
        }
    }
}

