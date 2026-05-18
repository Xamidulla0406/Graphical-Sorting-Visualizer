package sortingAlgorithms;

import arrayUtils.*;
import java.util.ArrayList;

public class MergeSort {

    public static void mergeSort() {
        System.out.println("You selected Merge Sort.");
        System.out.println("------------------------------------------");

        ArrayList<Integer> arr = GetFillPrintArray.getFillPrintArray();

        System.out.println("\nSTARTING RECURSIVE DIVIDE...");
        mergeSortRecursive(arr, 0, arr.size() - 1);

        System.out.println("\n==========================================");
        System.out.println("FINAL SORTED ARRAY:");
        PrintArray.printArray(arr);
    }

    private static void mergeSortRecursive(ArrayList<Integer> arr, int left, int right) {
        if(left < right) {
            int mid = left + (right - left) / 2;

            System.out.println("Dividing: " + arr.subList(left, right + 1));

            mergeSortRecursive(arr, left, mid);
            mergeSortRecursive(arr, mid + 1, right);

            merge(arr, left, mid, right);

            System.out.println("Merged Section: " + arr.subList(left, right + 1));
        }
    }

    private static void merge(ArrayList<Integer> arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i = 0; i < n1; i++)
            L[i] = arr.get(left + i);

        for(int j = 0; j < n2; j++)
            R[j] = arr.get(mid + 1 + j);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr.set(k, L[i]);
                i++;
            } else {
                System.out.println("  [Movement] Moving " + R[j] + " before " + L[i]);
                arr.set(k, R[j]);
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr.set(k, L[i]);
            i++;
            k++;
        }

        while (j < n2) {
            arr.set(k, R[j]);
            j++;
            k++;
        }
    }
}