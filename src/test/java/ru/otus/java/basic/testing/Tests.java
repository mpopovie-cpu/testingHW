package ru.otus.java.basic.testing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Tests {

    // Тесты для getElementsAfterLastOnez
    // обычный случай
    @Test
    public void testGetElementsAfterLastOne_NormalCase() {
        int[] input = {1, 2, 1, 2, 2};
        int[] expected = {2, 2};
        assertArrayEquals(expected, ArrayAfterLastOne.getElementsAfterLastOne(input));
    }

    // нет единиц
    @Test
    public void testGetElementsAfterLastOne_NoOnes() {
        int[] input = {2, 2, 2};
        assertThrows(RuntimeException.class, () -> ArrayAfterLastOne.getElementsAfterLastOne(input));
    }

    // единица в конце
    @Test
    public void testGetElementsAfterLastOne_SingleOneAtEnd() {
        int[] input = {2, 2, 1};
        int[] expected = {};
        assertArrayEquals(expected, ArrayAfterLastOne.getElementsAfterLastOne(input));
    }

    // один элемент
    @Test
    public void testGetElementsAfterLastOne_SingleElementOne() {
        int[] input = {1};
        int[] expected = {};
        assertArrayEquals(expected, ArrayAfterLastOne.getElementsAfterLastOne(input));
    }

    // несколько единиц
    @Test
    public void testGetElementsAfterLastOne_MultipleOnes() {
        int[] input = {1, 1, 2, 1, 2, 2};
        int[] expected = {2, 2};
        assertArrayEquals(expected, ArrayAfterLastOne.getElementsAfterLastOne(input));
    }

    // Тесты для checkArray
    // правильный массив
    @Test
    public void testCheckArray_ValidArrays() {
        assertTrue(ArrayCheck.checkArray(new int[]{1, 2}));
        assertTrue(ArrayCheck.checkArray(new int[]{1, 2, 2, 1}));
    }

    // только единицы
    @Test
    public void testCheckArray_OnlyOnes() {
        assertFalse(ArrayCheck.checkArray(new int[]{1, 1}));
    }

    // только двойки
    @Test
    public void testCheckArray_OnlyTwos() {
        assertFalse(ArrayCheck.checkArray(new int[]{2, 2, 2}));
    }

    // недопустимые числа
    @Test
    public void testCheckArray_InvalidNumbers() {
        assertFalse(ArrayCheck.checkArray(new int[]{1, 3}));
        assertFalse(ArrayCheck.checkArray(new int[]{0, 1, 2}));
    }

    // пустой массив
    @Test
    public void testCheckArray_EmptyArray() {
        assertFalse(ArrayCheck.checkArray(new int[]{}));
    }
}