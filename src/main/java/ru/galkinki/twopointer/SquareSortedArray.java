package ru.galkinki.twopointer;

import java.util.Arrays;

/*
Дан отсортированный массив от большего к меньшему.
Нужно возвести каждый элемент в квадрат,
чтобы результирующий массив был тоже отсортирован.
В задаче нужно использовать алгоритм двух указателей
 */
public class SquareSortedArray {

  /*
  Основная идея заключается в том,
  что мы будем двигаться по массиву с двух сторон:
  с начала и с конца, возводя элементы в квадрат и помещая их в результирующий массив

  Вот шаги алгоритма:

  1. Создайте результирующий массив той же длины, что и исходный массив.
  2. Установите два указателя: один указывает на начало исходного массива, а другой - на его конец.
  3. Начните двигаться по массиву с обоих концов, возводя элементы в квадрат и помещая их в результирующий массив.
  4. Следите за тем, чтобы значения в результирующем массиве шли от большего к меньшему.
   */
  public static int[] squareSortedArray(int[] arr) {
    int n = arr.length;
    int[] result = new int[n];
    int left = 0, right = n - 1;
    int resultIndex = n - 1;

    while (left <= right) {
      if (Math.abs(arr[left]) > Math.abs(arr[right])) {
        result[resultIndex] = arr[left] * arr[left];
        left++;
      } else {
        result[resultIndex] = arr[right] * arr[right];
        right--;
      }
      resultIndex--;
    }

    return result;
  }

  public static void main(String[] args) {
    int[] sortedArray = {-4, -2, 0, 2, 3, 5};
    int[] resultArray = squareSortedArray(sortedArray);
    System.out.println(Arrays.toString(resultArray));
  }
}
