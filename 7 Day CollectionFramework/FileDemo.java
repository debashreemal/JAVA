import java.io.File; //represnet file
import java.io.FileWriter; //write file
import java.io.IOException; //handle exception for file
import java.util.Scanner; //reuse scanner to read file

public class FileDemo {
    public static void main(String[] args) {
        
        String fileName = "example.txt";

        //WRITE
        try(FileWriter writer = new FileWriter(fileName)) { //creates file

            writer.write("Hello, first text written to the file.\n");
            writer.write("This is the second line of the file.\n");
            writer.write("This is the Last line of the file and I am Debss.\n");
            System.out.println("File written successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        //READ
        System.out.println("\nReading the file Backwards:");

        try(Scanner scanner = new Scanner(new File(fileName))) { //reads file

            while (scanner.hasNextLine()) { //is there any line to read??
                String line = scanner.nextLine(); //Yes, read the line
                System.out.println(line); //print to show the line

            }
        } catch (IOException e) {  //eg - file missing 
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
