package beginner_prblms.basic_strings;

public class RotateString {
  public static void main(String[] args) {
    String s = "abcde", g = "cdeab";

    System.out.println(check(s, g));
  }

  static boolean check(String s, String g) {
    if (s.length() != g.length()) {
      return false;
    }

    String d = s + s;

    return d.contains(g);
  }
}
