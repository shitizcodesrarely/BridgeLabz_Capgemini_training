package com.java.training;

import java.util.Arrays;

public class LongestConsecutive {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        Arrays.sort(arr);

        int count = 1;
        int max = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i-1]) {
                continue;
            }

            if (arr[i] == arr[i-1] + 1) {
                count++;
            } else {
                count = 1;
            }

            max = Math.max(max, count);
        }

        System.out.println("Longest Consecutive Run Length: " + max);
    }
}
