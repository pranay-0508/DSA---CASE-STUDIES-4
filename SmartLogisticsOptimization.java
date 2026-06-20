import java.util.*;

public class SmartLogisticsOptimization{

    // -------------------------------------------------
    // 1. Heap Sort
    // -------------------------------------------------
    public static void heapSort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;

        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }

    // -------------------------------------------------
    // 2. Counting Sort
    // -------------------------------------------------
    public static void countingSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();

        int[] count = new int[max + 1];

        for (int num : arr) {
            count[num]++;
        }

        int index = 0;

        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[index++] = i;
                count[i]--;
            }
        }
    }

    // -------------------------------------------------
    // 3. Radix Sort
    // -------------------------------------------------
    public static void radixSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSortForRadix(arr, exp);
        }
    }

    public static void countSortForRadix(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    // -------------------------------------------------
    // 4. Greedy Activity Selection
    // -------------------------------------------------
    static class Activity {
        int start, finish;

        Activity(int start, int finish) {
            this.start = start;
            this.finish = finish;
        }
    }

    public static void activitySelection(Activity[] activities) {

        Arrays.sort(activities, Comparator.comparingInt(a -> a.finish));

        System.out.println("\nSelected Delivery Schedules:");

        int lastFinish = activities[0].finish;

        System.out.println("Start: " + activities[0].start +
                " Finish: " + activities[0].finish);

        for (int i = 1; i < activities.length; i++) {
            if (activities[i].start >= lastFinish) {
                System.out.println("Start: " + activities[i].start +
                        " Finish: " + activities[i].finish);

                lastFinish = activities[i].finish;
            }
        }
    }

    // -------------------------------------------------
    // 5. 0/1 Knapsack using Dynamic Programming
    // -------------------------------------------------
    public static int knapsack(int capacity,
                               int[] weights,
                               int[] profits,
                               int n) {

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 0; i <= n; i++) {

            for (int w = 0; w <= capacity; w++) {

                if (i == 0 || w == 0) {
                    dp[i][w] = 0;
                }

                else if (weights[i - 1] <= w) {

                    dp[i][w] = Math.max(
                            profits[i - 1]
                                    + dp[i - 1][w - weights[i - 1]],
                            dp[i - 1][w]);
                }

                else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][capacity];
    }

    // -------------------------------------------------
    // Display Array
    // -------------------------------------------------
    public static void printArray(int[] arr) {
        for (int num : arr)
            System.out.print(num + " ");
        System.out.println();
    }

    // -------------------------------------------------
    // Main Method
    // -------------------------------------------------
    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println(" SMART LOGISTICS OPTIMIZATION SYSTEM ");
        System.out.println("======================================");

        // Heap Sort
        int[] orders = {45, 12, 78, 34, 23, 90, 11};

        System.out.println("\nOriginal Orders:");
        printArray(orders);

        heapSort(orders);

        System.out.println("Heap Sorted Orders:");
        printArray(orders);

        // Counting Sort
        int[] inventory = {4, 2, 2, 8, 3, 3, 1};

        System.out.println("\nOriginal Inventory Data:");
        printArray(inventory);

        countingSort(inventory);

        System.out.println("Counting Sorted Data:");
        printArray(inventory);

        // Radix Sort
        int[] deliveryIds = {170, 45, 75, 90, 802, 24, 2, 66};

        System.out.println("\nOriginal Delivery IDs:");
        printArray(deliveryIds);

        radixSort(deliveryIds);

        System.out.println("Radix Sorted Delivery IDs:");
        printArray(deliveryIds);

        // Greedy Activity Selection
        Activity[] deliveries = {
                new Activity(1, 2),
                new Activity(3, 4),
                new Activity(0, 6),
                new Activity(5, 7),
                new Activity(8, 9),
                new Activity(5, 9)
        };

        activitySelection(deliveries);

        // Dynamic Programming Knapsack
        int[] profits = {60, 100, 120};
        int[] weights = {10, 20, 30};
        int capacity = 50;

        int maxProfit = knapsack(
                capacity,
                weights,
                profits,
                profits.length
        );

        System.out.println("\nMaximum Profit Using Knapsack: "
                + maxProfit);

        // Complexity Analysis
        System.out.println("\n--------------------------------------");
        System.out.println("Algorithm Complexity Analysis");
        System.out.println("--------------------------------------");
        System.out.println("Heap Sort      : O(n log n)");
        System.out.println("Counting Sort  : O(n + k)");
        System.out.println("Radix Sort     : O(d × (n + k))");
        System.out.println("Greedy Method  : O(n log n)");
        System.out.println("0/1 Knapsack   : O(n × W)");
    }
}