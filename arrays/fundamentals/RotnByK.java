package arrays.fundamentals;

import java.util.ArrayList;

public class RotnByK {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5, 6 };

    int n = 2;

    System.out.println(rotn(arr, n));
  }

  static ArrayList<Integer> help(int[] arr, int k, ArrayList<Integer> nums) {
    for (int i = k; i < arr.length; i++) {
      nums.add(arr[i]);
    }

    for (int i = 0; i < k; i++) {
      nums.add(arr[i]);
    }

    return nums;
  }

  static ArrayList<Integer> rotn(int[] arr, int n) {
    return (help(arr, n, new ArrayList<>()));
  }
}
