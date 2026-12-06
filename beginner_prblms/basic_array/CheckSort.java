package beginner_prblms.basic_array;

public class CheckSort {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 7, 4, 5 };

    boolean b = true;

    for (int i = 1; i < arr.length - 1; i++) {
      if (arr[i] >= arr[i - 1] && arr[i] <= arr[i + 1]) {
        b = true;
      }

      else {
        b = false;
      }
    }

    if (b) {
      System.out.println("sorted");
    }

    else {
      System.out.println("not sorted");
    }
  }
}
