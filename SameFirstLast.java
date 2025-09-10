package com.codegnan.Arrays;
public class SameFirstLast {
    public static boolean sameFirstLast(int[] arr) {
        return arr.length >= 1 && arr[0] == arr[arr.length - 1];
    }

    public static void main(String[] args) {
        System.out.println(sameFirstLast(new int[]{2, 7, 8, 2})); // true
        System.out.println(sameFirstLast(new int[]{3, 2, 3}));    // true
        System.out.println(sameFirstLast(new int[]{2, 8, 9}));    // false
    }
}