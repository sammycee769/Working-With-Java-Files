import java.nio.file.Path;
import java.nio.file.Paths;

public class Pathfinder {


    static void main(String[] args) {
        String fileLocation = "a//b//c";
        Path path = Paths.get(fileLocation);
        System.out.println(path.getFileSystem());
    }
}
