
public class Practical4 {
    
    public void m2() {

        System.out.println(10/0);
    }
    public void m1() {

        m2();
        
    }

    public static void main(String[] args) {
        
        Practical4 obj = new Practical4();
        obj.m1();
    }
}
