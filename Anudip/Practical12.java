import java.util.ArrayList;

public class Practical12 {
 
    public static void main(String[] args) {
        
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(20);
        ArrayList arr1 = new ArrayList<>();
        arr1.add(10);
        arr1.add("String");

        System.out.println(arr);
        System.out.println(arr1);
    }
}
/*
Array : fixed size , homogenous int arr[] = new int[100] 
ArrayList : growable, stored in object format, null value, by default 10 size grows as per requirement like 50% or 3/2 + 1,
            Integer rollno = null,Easy for Traversal
*/