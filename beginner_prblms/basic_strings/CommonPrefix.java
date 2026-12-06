package beginner_prblms.basic_strings;

import java.util.Arrays;

public class CommonPrefix {
  public static void main(String[] args) {
    String[] arr = { "flowers", "flow", "fly", "flight" };

    System.out.println(soln(arr));
  }

  static String soln(String[] arr) {
    if (arr == null || arr.length == 0) {
      return "";
    }

    Arrays.sort(arr);

    String f = arr[0];
    String l = arr[arr.length - 1];

    StringBuilder str = new StringBuilder();

    int minLen = Math.min(f.length(), l.length());

    for (int i = 0; i < minLen; i++) {
      if (f.charAt(i) != l.charAt(i)) {
        break;
      }

      str.append(f.charAt(i));
    }

    return str.toString();
  }
}
