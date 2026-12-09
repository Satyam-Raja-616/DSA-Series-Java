package beginner_prblms.basic_recursion;

import java.util.ArrayList;

public class RevArr2 {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5 };

    System.out.println(rev(arr));
  }

  static ArrayList<Integer> help(int[] arr, int i, ArrayList<Integer> nums) {
    if (i < 0) {
      return nums;
    }

    nums.add(arr[i]);

    return (help(arr, i - 1, nums));
  }

  static ArrayList<Integer> rev(int[] arr) {
    return help(arr, arr.length - 1, new ArrayList<>());
  }
}
