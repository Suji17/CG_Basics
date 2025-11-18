package CoreJava;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.BufferedReader;

class File_notFound_Demo {

    public static void main(String args[])  {
    	
    	
        try {

            // File path
            File file = new File("C:\\Users\\Sujitha\\eclipse-workspace\\CG_Basics\\src\\CoreJava\\file.txt");

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("File content:");
            while((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (FileNotFoundException e) {
           System.out.println("File does not exist");
        } catch (Exception e) {
           System.out.println("Error: " + e.getMessage());
        }
    }
}
