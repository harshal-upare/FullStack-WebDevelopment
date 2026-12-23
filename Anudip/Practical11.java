
class WrongPin extends RuntimeException {

    public WrongPin(String str) {

        super(str);
    }
}
class InsufficientBalance extends RuntimeException {

    public InsufficientBalance(String str) {

        super(str);
    }
}

class ATM {

    int balance = 9000;
    int pin = 1234;
    InsufficientBalance obj;
    public void withdrawal(int amt) {

        if(amt > balance) {
            obj =  new InsufficientBalance("Insufficient Balance");
            System.out.println(obj.getMessage());
            obj.printStackTrace();
        } else
            balance -= amt;
    }
    public void checkPin(int pin) {

        if(pin != this.pin)
            throw new WrongPin("Incorrect Pin");
        else
            System.out.println("Correct Pin");
    }
}

public class Practical11 {

    public static void main(String[] args) {
        
        ATM obj = new ATM();
        obj.withdrawal(10000);
        obj.checkPin(12);
    }
}