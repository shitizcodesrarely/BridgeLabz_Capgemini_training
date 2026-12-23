

package com.java.training;

public class Kadane {
    public static void main(String[] args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};

        int sum = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            sum = Math.max(arr[i], sum + arr[i]);

            max = Math.max(max, sum);
        }

        System.out.println("Best Unbroken Streak Total: " + max);
    }
}
