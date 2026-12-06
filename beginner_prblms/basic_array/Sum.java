package beginner_prblms.basic_array;

public class Sum {
  public static void main(String[] args) {
    int arr[] = { 1, 2, 3, 4, 5 };

    int s = 0;

    for (int i = 0; i < arr.length; i++) {
      s += arr[i];
    }

    System.out.println(s);
  }
}
