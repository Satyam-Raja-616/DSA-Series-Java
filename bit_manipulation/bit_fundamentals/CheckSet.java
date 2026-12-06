package bit_manipulation.bit_fundamentals;

public class CheckSet {
  public static void main(String[] args) {
    int n = 5;
    int i = 0;

    boolean a = ((n >> i) & 1) == 1;
    System.out.println(a);
  }
}
