package bit_manipulation.problems;

public class Single1 {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 2, 4, 3, 1, 4 };

    System.out.println(soln(arr));
  }

  static int soln(int[] arr) {
    int u = 0;

    for (int n : arr) {
      u ^= n;
    }

    return u;
  }
}
