package basic;

public class countodd {
   public static void main(String[] args) {
    //define array
    int[] arr = {2,4,5,6};
    int oddcount=0;
    for (int i = 0; i < arr.length; i++) {
        //if number divisable by two its odd so increamented counter
        if (arr[i]%2 == 0) {
            oddcount++;
        }
    }
    System.err.println(oddcount);
   }
}
