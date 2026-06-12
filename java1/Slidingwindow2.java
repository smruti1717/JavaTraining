package java1;

public class Slidingwindow2 {
    public static void main(String[] args) {

        int arr[] = {2,4,6,8,10};
        int k = 2;

        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        
        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum - arr[i - k] + arr[i];

            if (windowSum > maxSum) {
                maxSum = windowSum;
            }
        }

        double maxAverage = (double) maxSum / k;

        System.out.println("Highest Average = " + maxAverage);
    }
}