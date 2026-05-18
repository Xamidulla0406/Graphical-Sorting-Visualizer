package arrayUtils;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class GetFillPrintArray {
    static Scanner scanner = new Scanner(System.in);

    public static ArrayList<Integer> getFillPrintArray() {
        int sizeOfArray;
        System.out.print("Please enter the size of the array: ");
        sizeOfArray = scanner.nextInt();

        while (sizeOfArray <= 0) {
            System.out.print("Please enter a positive number: ");
            sizeOfArray = scanner.nextInt();
        }

        ArrayList<Integer> arr = new ArrayList<>(sizeOfArray);

        System.out.println("\nChoose input method:");
        System.out.println("1. Randomly generated elements");
        System.out.println("2. Manually enter elements");
        System.out.print("Option: ");
        int choice = scanner.nextInt();

        if (choice == 2) {
            // Manual Input Logic
            for (int i = 0; i < sizeOfArray; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                arr.add(scanner.nextInt());
            }
        } else {
            Random random = new Random();
            for (int i = 0; i < sizeOfArray; i++) {
                arr.add(random.nextInt(100) + 1);
            }
            System.out.println("Array filled with random elements (1-100):");
        }

        PrintArray.printArray(arr);
        return arr;
    }
}