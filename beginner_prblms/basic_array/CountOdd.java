package beginner_prblms.basic_array;

public class CountOdd {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5 };

    int c = 0;

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] % 2 != 0) {
        c++;
      }
    }

    System.out.println(c);
  }
}
