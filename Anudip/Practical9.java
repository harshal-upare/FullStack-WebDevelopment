import java.util.Scanner;

public class Practical9 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Numerator : ");
            int a = sc.nextInt();
            System.out.println("Denominator : ");
            int b = sc.nextInt();
            System.out.println(a/b);
        }
        catch(NullPointerException e) {
            e.printStackTrace();
        }
        finally {
            sc.close();
            System.out.println("Hello");
        }
    }
}
