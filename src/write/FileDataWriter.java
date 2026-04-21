package write;

import javax.imageio.IIOException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDataWriter {

    public static void writeFile(String text, Path path) {
        try {
            Files.write(path,text.getBytes());
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
    public static String readFile(Path path) {
        try {
            return Files.readString(path);
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    public static void deleteFile(Path path) {
        try {
            Files.deleteIfExists(path);
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
    public static void deleteDirectory(Path path) {
        try {
            Files.deleteIfExists(path);
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
    public static void createFile(Path path) {
        try {
            Files.createFile(path);
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
    public static void createDirectory(Path path) {
        try {
            Files.createDirectory(path);
        }catch (IOException e){
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
    public static void updateFile(String text,Path path) {
      String message = readFile(path);
      writeFile(message+" "+text,path);
    }
    public static int countWords(Path path) {
        String[] words = readFile(path).split("[^a-zA-Z0-9]");
        return words.length;
    }
}
