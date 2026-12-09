package beginner_prblms.basic_recursion;

public class SumElem2 {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5 };
    int s = arr[0];
    int e = arr[arr.length - 1];

    System.out.println(sum(arr, s, e));
  }

  static int sum(int[] arr, int s, int e) {
    if (arr.length == 0) {
      return 0;
    }

    if (s == e) {
      return s;
    }

    return (s + sum(arr, s + 1, e));
  }
}
