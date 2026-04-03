package ru.otus.java.basic.testing;
import java.util.Arrays;

public class ArrayAfterLastOne {

    public static int[] getElementsAfterLastOne(int[] arr) {
        int lastIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) lastIndex = i;
        }
        if (lastIndex == -1) throw new RuntimeException("В массиве нет единиц");
        return Arrays.copyOfRange(arr, lastIndex + 1, arr.length);
    }

    public static void main(String[] args) {
        int[] example1 = {1, 2, 1, 2, 2};
        System.out.println(Arrays.toString(getElementsAfterLastOne(example1)));

        int[] example2 = {2, 2, 2, 2};
        try {
            System.out.println(Arrays.toString(getElementsAfterLastOne(example2)));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
