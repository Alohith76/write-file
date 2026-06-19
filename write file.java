import java.io.FileWriter;
import java.io.IOException;

public class StudentFileWrite {
    public static void main(String[] args) {
        String content = "Name: Lohith\nRoll No: 101\nCourse: B.Tech";

        try {
            FileWriter fw = new FileWriter("student.txt");
            fw.write(content);
            fw.close();
            System.out.println("Content written successfully to student.txt");
        } catch (IOException e) {
            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }
}