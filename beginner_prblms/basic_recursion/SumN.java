package beginner_prblms.basic_recursion;

public class SumN {
  public static void main(String[] args) {
    int n = 8;

    System.out.println(sum(n));
  }

  static int sum(int n) {
    if (n == 1 || n == 0) {
      return n;
    }

    return n + sum(n - 1);
  }
}
