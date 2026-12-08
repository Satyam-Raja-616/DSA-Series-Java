package beginner_prblms.basic_strings;

import java.util.Arrays;

public class Anagram {
  public static void main(String[] args) {
    System.out.println(check("listen", "silent"));
    System.out.println(check("rat", "car"));
  }

  static boolean check(String s, String g) {
    if (s.length() != g.length()) {
      return false;
    }

    char[] arr1 = s.toCharArray();
    char[] arr2 = s.toCharArray();

    Arrays.sort(arr1);
    Arrays.sort(arr2);

    return (Arrays.equals(arr1, arr2));
  }
}
