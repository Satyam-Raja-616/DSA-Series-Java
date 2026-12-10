package recursion.implementation_prblms;

import java.util.ArrayList;

public class Reverse {
  public static void main(String[] args) {
    int[] arr = { 4, 1, 3, 2 };
    
    System.out.println(soln(arr));
  }

  static ArrayList<Integer> soln(int[] arr) {
    return (help(arr, arr.length - 1, new ArrayList<>()));
  }

  static ArrayList<Integer> help(int[] arr, int x, ArrayList<Integer> nums) {
    if (x < 0) {
      return nums;
    }

    else {
      nums.add(arr[x]);
    }

    return (help(arr, x - 1, nums));
  }
}
