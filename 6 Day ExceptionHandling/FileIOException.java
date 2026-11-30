
import java.io.IOException;

public class FileIOException {
    public static void main(String[] args) {
        try{
            fileError();
        }catch(IOException e){
            System.out.println("Exception: " + e.getMessage());
        }
    }

    public static void fileError() throws IOException{
        throw new IOException("File Reading Error");
    }
}

//used when program tries to read or write data outside program and something goes wrong
// eg - opening file that doenst exist or save file with no storage
