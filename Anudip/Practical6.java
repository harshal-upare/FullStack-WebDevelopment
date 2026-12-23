
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Practical6 {

    //delegates Responsibility to the caller
    public void m1() throws FileNotFoundException {

        FileReader f = new FileReader("abx.txt");
    }
    public static void main(String[] args) throws FileNotFoundException,EOFException,Exception {
        
        Practical6 obj = new Practical6();
        obj.m1();
    }
}