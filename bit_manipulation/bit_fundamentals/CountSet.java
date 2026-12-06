package bit_manipulation.bit_fundamentals;

public class CountSet {
  public static void main(String[] args) {
    int n = 15;

    int c = 0;

    while (n > 0) {
      c += (n & 1);

      n >>= 1;
    }

    System.out.println(c);
  }
}
