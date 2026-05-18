package arrayUtils;

import java.util.ArrayList;

public class PrintArray {
    public static void printArray(ArrayList<Integer> arr) {
        System.out.print("[");
        for(int i = 0; i < arr.size(); i++) {
            System.out.print(arr.get(i));
            if (i < arr.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        System.out.println("------------------------------------------");
    }
}