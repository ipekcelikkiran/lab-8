import java.util.Scanner;
import java.util.Arrays;

public class ChocolateDistribution {

    public static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);

            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }


        mergeSort(arr, 0, n - 1);


        int minDifference = Integer.MAX_VALUE;


        int startIndex = 0;


        for (int i = 0; i <= n - m; i++) {


            int difference = arr[i + m - 1] - arr[i];


            if (difference < minDifference) {
                minDifference = difference;
                startIndex = i;
            }
        }


        int[] selectedPackets = new int[m];


        for (int i = 0; i < m; i++) {
                selectedPackets[i] = arr[startIndex + i];
        }


        return selectedPackets;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the chocolates in each packet:");

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] result = findMinDifference(arr, m);

        if (result == null) {
            System.out.println("Invalid number of students!");
        } else {

            int minDifference = result[m - 1] - result[0];

            System.out.println("Selected packets: " + Arrays.toString(result));
            System.out.println("Minimum difference: " + minDifference);
        }

        input.close();
    }
}
