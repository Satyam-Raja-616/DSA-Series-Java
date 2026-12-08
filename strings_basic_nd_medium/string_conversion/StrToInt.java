package strings_basic_nd_medium.string_conversion;

public class StrToInt {
  public static void main(String[] args) {
    String str = "-12345hehe";

    int t = 0;
    int s = 1;

    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);

      if (i == 0 && (c == '-' || c == '+')) {
        if (c == '-') {
          s = -1;
        }
        continue;
      }

      else if (!Character.isDigit(c)) {
        break;
      }

      t = 10 * t + val(c);
    }

    t *= s;
    System.out.println(t);
  }

  static int val(char c) {

    return switch (c) {
      case '1' -> 1;
      case '2' -> 2;
      case '3' -> 3;
      case '4' -> 4;
      case '5' -> 5;
      case '6' -> 6;
      case '7' -> 7;
      case '8' -> 8;
      case '9' -> 9;
      default -> 0;
    };
  }
}
