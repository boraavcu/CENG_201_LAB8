package Exercise1;

import java.util.Scanner;

public class ChocolateDistribution {

    // Splits the array recursively until subarrays reach size 1, then merges them in order
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    // Merges two sorted halves [left..mid] and [mid+1..right] back into arr
    public static void merge(int[] arr, int left, int mid, int right) {
        int leftSize = mid - left + 1;
        int rightSize = right - mid;

        int[] leftArr = new int[leftSize];
        int[] rightArr = new int[rightSize];

        for (int i = 0; i < leftSize; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < rightSize; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        // Pick the smaller front element from the two temp arrays
        while (i < leftSize && j < rightSize) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // Copy any leftover elements from the left or right subarray
        while (i < leftSize) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < rightSize) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // Sorts the packets and returns the m consecutive packets with the smallest difference
    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }

        mergeSort(arr, 0, n - 1);

        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;

        // Check every consecutive window of size m in the sorted array
        for (int i = 0; i <= n - m; i++) {
            int diff = arr[i + m - 1] - arr[i];

            if (diff < minDifference) {
                minDifference = diff;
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

        int[] packets = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] selected = findMinDifference(packets, m);

        if (selected == null) {
            System.out.println("Invalid number of students!");
        } else {
            // Print the selected array manually without using java.util.Arrays
            System.out.print("Selected packets: [");
            for (int i = 0; i < selected.length; i++) {
                System.out.print(selected[i]);
                if (i < selected.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");

            int minDiff = selected[m - 1] - selected[0];
            System.out.println("Minimum difference: " + minDiff);
        }

        input.close();
    }
}