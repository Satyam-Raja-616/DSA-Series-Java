package beginner_prblms.basic_array;

import java.util.ArrayList;

public class Reverse {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5 };

    ArrayList<Integer> nums = new ArrayList<>();

    for (int i = arr.length - 1; i >= 0; i--) {
      nums.add(arr[i]);
    }

    System.out.println(nums);
  }
}
