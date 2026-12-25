package basic;

public class sum {
    public static void main(String[] args) {

        int[] array = { 2, 3, 5, 6 };// define array
        int sum = 0; // sum stores here

        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i]; // adds valude of sum of array element
        }

        System.out.println(sum); // print sum
    }

}