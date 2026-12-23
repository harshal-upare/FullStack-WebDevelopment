
public class Practical5 {    
    
    public static void main(String[] args) {
        
        int[] arr= {11,22,11,2,33,22,22};

        int len = arr.length;

        for(int i = 0; i < len; i++) {
            
            int number = arr[i];
            int count = 1;

            for(int j = i+1 ; j < len; j++) {
                if(arr[i] == arr[j]) {
                    count++;
                }
            }
            System.out.println(number + " " + count);
        }
    }
}
