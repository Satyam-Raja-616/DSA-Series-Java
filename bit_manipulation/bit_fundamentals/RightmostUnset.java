package bit_manipulation.bit_fundamentals;

public class RightmostUnset {
  public static void main(String[] args) {
    int n = 13;
    System.out.println(Integer.toBinaryString(n));

    System.out.println(set(n));
    System.out.println(Integer.toBinaryString(set(n)));
  }

  static int set(int n) {
    return n | (n + 1);
  }
}
