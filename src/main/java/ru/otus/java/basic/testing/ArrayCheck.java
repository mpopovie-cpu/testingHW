package ru.otus.java.basic.testing;
import java.util.Arrays;

public class ArrayCheck {

    public static boolean checkArray(int[] arr) {
        boolean hasOne = false, hasTwo = false;
        for (int num : arr) {
            if (num == 1) hasOne = true;
            else if (num == 2) hasTwo = true;
            else return false;
        }
        return hasOne && hasTwo;
    }

    public static void main(String[] args) {
        System.out.println(checkArray(new int[]{1, 2}));
        System.out.println(checkArray(new int[]{1, 1}));
        System.out.println(checkArray(new int[]{1, 3}));
        System.out.println(checkArray(new int[]{1, 2, 2, 1}));
        System.out.println(checkArray(new int[]{2, 2, 2}));
    }
}