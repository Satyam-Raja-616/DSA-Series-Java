package beginner_prblms.basic_strings;

public class LargestOdd {
  public static void main(String[] args) {
    String str = "2190";

    int l = (int) (str.charAt(0));

    for (int i = 0; i < str.length(); i++) {
      int x = (int) (str.charAt(i));

      if (x % 2 != 0) {
        l = x;

        if (x > l) {
          l = x;
        }
      }
    }

    System.out.println((char) (l));
  }
}
