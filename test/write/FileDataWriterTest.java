package write;


import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileDataWriterTest {

    @Test
    void writeFile() {
        try {
            String fileLocation = "/home/semi/IdeaProjects/passwordvalidator/src/create/numbers.txt";
            Path path = Path.of(fileLocation);
            String text = """
                    10,100,1000,""";
            FileDataWriter.writeFile(text,path);
            String dataFromFile = Files.readString(path);
            assertEquals(text,dataFromFile);
        }catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Test
    void readFile() {
        String fileLocation = "/home/semi/IdeaProjects/passwordvalidator/src/create/numbers.txt";
        Path path = Path.of(fileLocation);
        String text = """
                10,100,1000,""";

        String dataFromFile = FileDataWriter.readFile(path);
        assertEquals(text,dataFromFile);
    }

    @Test
    void deleteFile() {
        String fileLocation = "/home/semi/IdeaProjects/passwordvalidator/src/create";
        Path path = Path.of(fileLocation,"number.pdf");
        FileDataWriter.createFile(path);
        FileDataWriter.deleteFile(path);
        assertFalse(Files.exists(path));
    }
    @Test
    void deleteDirectory() {
        String fileLocation = "//home/semi/IdeaProjects/passwordvalidator/src/creaated";
        Path path = Path.of(fileLocation);
        FileDataWriter.createDirectory(path);
        FileDataWriter.deleteDirectory(path);
        assertFalse(Files.exists(path));
    }
    @Test
    void updateFile() {
        String fileLocation = "/home/semi/IdeaProjects/passwordvalidator/src/create/number.txt";
        Path path = Path.of(fileLocation);
        String text = """
                   2000""";
        FileDataWriter.updateFile(text,path);
        String dataFromFile = FileDataWriter.readFile(path);
        String textRead = "2000 1200 2000";
        assertEquals(textRead,dataFromFile);
    }
    @Test
    void countWords(){
        String fileLocation = "/home/semi/Downloads/words.txt";
        Path path = Path.of(fileLocation);
        int count = 3;
        assertEquals(count,FileDataWriter.countWords(path));

    }
}