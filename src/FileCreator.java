import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileCreator {
    static void main(String[] args) {
        try {
            String directory = "/home/semi/IdeaProjects/passwordvalidator/src/create";
            Path path = Path.of(directory,"number.pdf");
            System.out.println("Path: " + path);
            Files.createFile(path);
        }catch (IOException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
