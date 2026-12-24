
import java.util.InputMismatchException;
import java.util.Scanner;

class ATM {

    int balance;
    short pinNumber = 1234;
    int withdrawalamt;

    public void Withdrawal_amt(int withdrawalamt) {

        try {

            if(withdrawalamt >= balance)
                throw new Exception();
            else
                balance -= withdrawalamt; 
        }
        catch(Exception e) {

            e.printStackTrace();
        }
    }
    public void show_balance() {

        System.out.println("Balacne : " + balance);
    }
    public boolean passwordComparison(int enteredPinNumber) {

        try {
            if(pinNumber != enteredPinNumber)
                throw new Exception();
            else {
                System.out.println("PassWord Match Successfully"); 
                return true;
            }
        } 
        catch (Exception e) {
            System.out.println("Password DOnt Match");
            e.printStackTrace();
        }
        return false;
    }
}

public class Practical3 {
    
    public static void main(String[] args) {
        
        boolean a = 25 >= 10;
        System.out.println(a);
        ATM obj = new ATM();
        Scanner sc = new Scanner(System.in);

        System.out.println("Wlc ATM");
        System.out.println("Enter Operation To Be Performed : \n1-Withdrawal\n2-Show Balance");
        try {
            
            int ch = sc.nextInt();
            System.out.println("Enter Pin : ");
            int pin = sc.nextInt();
            if(obj.passwordComparison(pin)) {
                switch (ch) {
                    case 1:
                        System.out.println("Enter Withdrawal Amt : ");
                        int amt = sc.nextInt();
                        obj.Withdrawal_amt(amt);
                        break;
                    case 2:
                        obj.show_balance();
                        break;
                    default:
                        System.out.println("Inavlid Choice");
                        break;
                }
            }
        } catch (InputMismatchException e) {
            e.printStackTrace();
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
