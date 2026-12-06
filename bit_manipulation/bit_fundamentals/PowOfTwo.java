package bit_manipulation.bit_fundamentals;

public class PowOfTwo {
  public static void main(String[] args) {
    int n = 68;

    boolean a = (n & (n - 1)) == 0;

    System.out.println(a);
  }
}
