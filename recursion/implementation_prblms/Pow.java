package recursion.implementation_prblms;

public class Pow {
  public static void main(String[] args) {
    double x = 2.0;
    int p = -2;

    System.out.println(soln(x, p));
  }

  static double soln(double n, int x) {
    if (x == 0)
      return 1.0;

    if (x >= 0) {
      return helpPos(n, x, 1);
    }

    else {
      return helpNeg(n, -x, 1);
    }
  }

  static double helpPos(double n, int x, int c) {
    if (c == x) {
      return n;
    }
    return n * helpPos(n, x, c + 1);
  }

  static double helpNeg(double n, int x, int c) {
    if (c == x) {
      return (1 / n);
    }
    return (1 / n) * helpNeg(n, x, c + 1);
  }
}
