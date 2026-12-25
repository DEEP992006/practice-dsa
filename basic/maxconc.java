package basic;

import java.util.HashMap;

public class maxconc {

    public static void main(String[] args) {
        int[] arr = { 2, 3, 2, 3, 2, 2, 2 };
        HashMap<Integer, Integer> freq = new HashMap<>();
        int item = arr[0];
        int maxfreq = 0;
        for (int i : arr) {
            int currentfreq = freq.getOrDefault(arr[i], 0) + 1;
            freq.put(arr[i], currentfreq);

            if (maxfreq < currentfreq) {
                maxfreq = currentfreq;
                item = arr[i];
            }

        }
        System.out.println(maxfreq);
        System.out.println(item);
    }
}