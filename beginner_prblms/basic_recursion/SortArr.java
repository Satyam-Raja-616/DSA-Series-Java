package beginner_prblms.basic_recursion;

public class SortArr {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5 };

    System.out.println(checkAsc(arr));

    System.out.println(checkDesc(arr));
  }

  static boolean asc(int[] arr, int i) {
    if (i == arr.length - 1) {
      return true;
    }

    if (arr[i] > arr[i + 1]) {
      return false;
    }

    return (asc(arr, i + 1));
  }

  static boolean checkAsc(int[] arr) {
    return (asc(arr, 0));
  }

  static boolean desc(int[] arr, int i) {
    if (i == 0) {
      return true;
    }

    if (arr[i] < arr[i - 1]) {
      return false;
    }

    return (desc(arr, i - 1));
  }

  static boolean checkDesc(int[] arr) {
    return (desc(arr, arr.length - 1));
  }
}
