package sem.chapter_6;
import java.io.*;

class io {
    public static void main(String[] args) {
        int data;
        
        try {
            FileReader fr = new FileReader("./sem/chapter_6/test.txt");

            while ((data = fr.read()) != -1) {
                System.out.print((char) data);
            }
            fr.close();
        } catch (FileNotFoundException e) {
            System.out.println("File does not exist");
        } catch (IOException e) {
            System.out.println("IO exception occurred");
        }
        
        try {
            FileWriter fw = new FileWriter("./sem/chapter_6/test.txt", true);
            fw.write("Hello world\n");
            fw.write("This is written by Java FileWriter");
            fw.close();
        } catch (IOException e) {
            System.out.println("IO exception occurred");
        }

    }    
}
