package beginner_prblms.basic_recursion;

public class Prime {
  public static void main(String[] args) {
    int n = 9;

    System.out.println(check(n));
  }

  static boolean help(int n, int i) {
    if (i * i > n) {
      return true;
    }

    if (n % i == 0) {
      return false;
    }

    return (help(n, i + 1));
  }

  static boolean check(int n) {
    if (n <= 1) {
      return false;
    }

    return help(n, 2);
  }
}
