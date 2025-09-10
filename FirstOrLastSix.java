package com.codegnan.Arrays;
public class FirstOrLastSix {
    public static boolean firstLast6(int[] arr) {
        return arr.length > 0 && (arr[0] == 6 || arr[arr.length - 1] == 6);
    }

    public static void main(String[] args) {
        System.out.println(firstLast6(new int[]{1, 2, 6}));     // true
        System.out.println(firstLast6(new int[]{1, 2, 5}));     // false
        System.out.println(firstLast6(new int[]{6, 89, 20}));   // true
    }
}
