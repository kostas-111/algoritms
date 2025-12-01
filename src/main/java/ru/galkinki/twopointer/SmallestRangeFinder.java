package ru.galkinki.twopointer;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
Необходимо разработать алгоритм нахождение наименьшего диапазона
с данным количеством различных элементов.
У вас есть отсортированный массив целых чисел и число k.
Ваша задача - найти наименьший диапазон в массиве, который содержит
как минимум k различных элементов.

Временная сложность: O(n) - каждый элемент добавляется и удаляется из окна максимум один раз

Пространственная сложность: O(n) - HashSet для проверки уникальных элементов:
в худшем случае O(n), если все элементы уникальны
 */
public class SmallestRangeFinder {

  public static int[] findSmallestRange(int[] nums, int k) {

    if (nums == null || nums.length == 0 || k <= 0) {
      return null;
    }

    /*
    Проверяем, есть ли вообще k различных элементов в массиве
     */
    Set<Integer> uniqueElements = new HashSet<>();
    for (int num : nums) {
      uniqueElements.add(num);
    }
    if (uniqueElements.size() < k) {
      return null;
    }

    int n = nums.length;
    int left = 0;
    int right = 0;
    int minRange = Integer.MAX_VALUE;
    int[] result = new int[2];

    Map<Integer, Integer> window = new HashMap<>();

    while (right < n) {
      int num = nums[right];
      window.put(num, window.getOrDefault(num, 0) + 1);

      while (window.size() >= k) {
        int currentRange = right - left;

        if (currentRange < minRange) {
          minRange = currentRange;
          result = new int[] {left, right};
        }

        int leftNum = nums[left];
        window.put(leftNum, window.get(leftNum) - 1);
        if (window.get(leftNum) == 0) {
          window.remove(leftNum);
        }
        left++;
      }
      right++;
    }

    return result;
  }

  public static void main(String[] args) {
    int[] nums = {1, 3, 5, 7, 9};
    int k = 3;
    int[] result = findSmallestRange(nums, k);
    if (result != null) {
      System.out.println("Наименьший диапазон с " + k + " различными элементами: " + Arrays.toString(result));
    } else {
      System.out.println("Такой диапазон не существует.");
    }
  }
}
