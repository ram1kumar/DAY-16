package com.codegnan.Arrays;
public class SumFirstTwo {
    public static int sumFirstTwo(int[] arr) {
        if (arr.length == 0) return 0;
        if (arr.length == 1) return arr[0];
        return arr[0] + arr[1];
    }

    public static void main(String[] args) {
        System.out.println(sumFirstTwo(new int[]{1, 2, 3}));   // 3
        System.out.println(sumFirstTwo(new int[]{5, 5}));      // 10
        System.out.println(sumFirstTwo(new int[]{8, 2, 1, 4}));// 10
        System.out.println(sumFirstTwo(new int[]{}));          // 0
    }
}
