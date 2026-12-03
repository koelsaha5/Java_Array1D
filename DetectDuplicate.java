import java.util.Scanner;
import java.util.Arrays;

public class DetectDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array :");
        int n = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();     // as it is an integer array
            // array has been created
        }
        System.out.println("The array is:" + Arrays.toString(a));

        // detect duplicate - also return the first index of the element
        // picking one element from an array - comparing [== to check if equal] it with other elements
        // (starting the comparison from the next element so i+1 in the inner loop
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                // comparing if they are equal or not - IF statement
                if (a[i] == a[j]) {
                    System.out.println("Duplicate found :"+ a[i]);
                    System.out.println("First index : "+ i);
                    System.out.println("Duplicate index : "+ j);

                    return;
                }
            }
        }
        System.out.println("No duplicate found");  // this will be printed outside the loop
    }
}
