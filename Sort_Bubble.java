import java.util.Scanner;
import java.util.Arrays;

public class Sort_Bubble {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array :");
        int n = sc.nextInt();

        // create an array -
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the array" + Arrays.toString(arr));

        // Bubble sort
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-1; j++) {
                // arranging in ascending order -- arr[j] and arr[j+1] comparison
                if (arr[j] <= arr[j + 1]) {
                    System.out.println("No change");
                }
                else { // (arr[j] > arr[j + 1]) ---> swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("The sorted array is :" + Arrays.toString(arr));
    }
}
