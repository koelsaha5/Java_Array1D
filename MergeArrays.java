import java.util.Scanner;
import java.util.Arrays;

public class MergeArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // first array length
        System.out.println("Enter the length of the first array :");
        int n = sc.nextInt();
        // second array length
        System.out.println("Enter the length of the second array :");
        int m = sc.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("The first array is :" + Arrays.toString(a)); // first array has been created

        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
        System.out.println("The second array is :" + Arrays.toString(b)); // second array has been created

        // Merge
        // 3rd array creation - size : n+m
        int[] c = new int[n + m];  // indexes created
        for (int i = 0; i < n; i++) {
            c[i] = a[i];  // copying all elements of a into c array

        }
        for (int i = 0; i < m; i++) {  // copying the second array
            c[n + i] = b[i];
        }
        System.out.println("The merged array is :" + Arrays.toString(c));
    }

}
