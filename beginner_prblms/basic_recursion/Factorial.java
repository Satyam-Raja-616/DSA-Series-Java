package beginner_prblms.basic_recursion;

public class Factorial {
  public static void main(String[] args) {
    int n = 6;

    System.out.println(sum(n));
  }

  static int sum(int n) {
    if (n == 1 || n == 0) {
      return 1;
    }

    return n * sum(n - 1);
  }
}
