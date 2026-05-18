package sortingAlgorithms;

import arrayUtils.*;
import java.util.ArrayList;

public class RadixSort {

    public static void radixSort() {
        System.out.println("You selected Radix Sort.");
        System.out.println("------------------------------------------");

        ArrayList<Integer> arr = GetFillPrintArray.getFillPrintArray();

        System.out.println("\nSTARTING RADIX SORT (Digit-by-Digit)...");
        radixSortAlgorithm(arr);

        System.out.println("\n==========================================");
        System.out.println("FINAL SORTED ARRAY:");
        PrintArray.printArray(arr);
    }

    private static int getMax(ArrayList<Integer> arr) {
        int maxVal = arr.get(0);
        for(int i = 1; i < arr.size(); i++) {
            if(arr.get(i) > maxVal)
                maxVal = arr.get(i);
        }
        return maxVal;
    }

    private static void countingSort(ArrayList<Integer> arr, int exp) {
        int n = arr.size();
        int[] output = new int[n];
        int[] count = new int[10];

        System.out.println("\n[Pass] Sorting by " + (exp == 1 ? "Units" : exp == 10 ? "Tens" : "Hundreds") + " place:");

        for(int i = 0; i < n; i++)
            count[(arr.get(i) / exp) % 10]++;

        for(int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for(int i = n - 1; i >= 0; i--) {
            int digit = (arr.get(i) / exp) % 10;
            output[count[digit] - 1] = arr.get(i);
            count[digit]--;
        }

        for(int i = 0; i < n; i++)
            arr.set(i, output[i]);

        System.out.println("Current arrangement: " + arr);
    }

    private static void radixSortAlgorithm(ArrayList<Integer> arr) {
        int maxVal = getMax(arr);

        for(int exp = 1; maxVal / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }
}