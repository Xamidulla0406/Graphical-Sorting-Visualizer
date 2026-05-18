package sortingAlgorithms;

import arrayUtils.*;
import java.util.ArrayList;

public class SelectionSort {
    public static void selectionSort() {
        System.out.println("You selected Selection Sort.");
        System.out.println("------------------------------------------");

        ArrayList<Integer> arr = GetFillPrintArray.getFillPrintArray();
        int n = arr.size();

        for(int i = 0; i < n - 1; i++) {
            int minIndex = i;
            System.out.println("\n--- Step " + (i + 1) + " ---");
            System.out.println("Current state: " + arr);
            System.out.println("Searching for minimum starting from index " + i + " (Value: " + arr.get(i) + ")");

            for(int j = i + 1; j < n; j++) {
                if(arr.get(j) < arr.get(minIndex)) {
                    System.out.println("  [New Minimum Found] " + arr.get(j) + " is less than " + arr.get(minIndex));
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                System.out.println("  [SWAPPING] index " + i + " (" + arr.get(i) + ") with index " + minIndex + " (" + arr.get(minIndex) + ")");
                int temp = arr.get(i);
                arr.set(i, arr.get(minIndex));
                arr.set(minIndex, temp);
            } else {
                System.out.println("  [STAY] Index " + i + " is already the smallest.");
            }
        }

        System.out.println("\n==========================================");
        System.out.println("FINAL SORTED ARRAY:");
        PrintArray.printArray(arr);
    }
}