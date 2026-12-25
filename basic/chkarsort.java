package basic;

public class chkarsort {
    public static void main(String[] args) {
        int[] arr = {2,3,8,6,6};
        boolean isshort = true;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i+1]) {
                isshort = false;
            }
        }

        if (isshort) {
            System.out.println("array is sorted");
        }
        else{
            System.out.println("array is not sorted");
        }
    }
}