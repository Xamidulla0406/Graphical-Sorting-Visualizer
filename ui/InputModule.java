package ui;

import java.util.Scanner;
import sortingAlgorithms.*;

public class InputModule {
    public static void inputModule() {
        int option;
        Scanner scanner = new Scanner(System.in);

        do {
            MainMenuModule.mainMenuModule();
            System.out.print("\nPlease choose an option (1-4): ");
            option = scanner.nextInt();

            switch(option) {
                case 1:
                    System.out.println("------------------------------------------");
                    SelectionSort.selectionSort();
                    break;
                case 2:
                    System.out.println("------------------------------------------");
                    MergeSort.mergeSort();
                    break;
                case 3:
                    System.out.println("------------------------------------------");
                    RadixSort.radixSort();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("------------------------------------------");
                    System.out.println("Invalid option!");
            }
        } while(option != 4);
    }
}