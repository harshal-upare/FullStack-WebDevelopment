
class Demo {

    int a;
    public Demo(int a) {

        this.a = a;
    }
    public void m1() {

        System.out.println("a value : " + this.a);
    }
}

class Memo extends  Demo {

    int b;
    public Memo(int a, int b) {

        super(a);
        this.b = b;
    }
    
    public void m2() {
        
        super.m1();
        System.out.println("b value : " + this.b);
    }

}
public class Practical10 {

    public static void main(String[] args) {

        Memo obj = new Memo(10,200);
        obj.m2();
    }
    
}
