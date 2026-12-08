package strings_basic_nd_medium.string_conversion;

public class RomanToInt {
  public static void main(String[] args) {
    String r = "xix";
    System.out.println(conv(r));
  }

  static int conv(String s) {
    int t = 0;
    s = s.toUpperCase();

    for (int i = 0; i < s.length(); i++) {
      int x = val(s.charAt(i));

      if (i < s.length() - 1 && x < val(s.charAt(i + 1))) {
        t -= x;
      } else {
        t += x;
      }
    }

    return t;
  }

  static int val(char c) {
    return switch (c) {
      case 'I' -> 1;
      case 'V' -> 5;
      case 'X' -> 10;
      case 'L' -> 50;
      case 'C' -> 100;
      case 'D' -> 500;
      case 'M' -> 1000;
      default -> 0;
    };
  }
}
