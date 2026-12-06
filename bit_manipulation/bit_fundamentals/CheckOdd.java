package bit_manipulation.bit_fundamentals;

public class CheckOdd {
  public static void main(String[] args) {
    int n = 7;

    boolean a = ((n & 1) == 1);

    System.out.println(a);
  }
}
