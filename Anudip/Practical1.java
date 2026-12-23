
import java.util.*;

public class Practical1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter Numerator");
            int a = sc.nextInt();

            System.out.println("Enter Denominator");
            int b = sc.nextInt();

            System.out.println(a/b);
        }
        catch(ArithmeticException e) {
            
            System.out.println(e);
            System.out.println(e.toString());
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}