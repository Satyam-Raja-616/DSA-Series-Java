package beginner_prblms.basic_recursion;

public class StrPalindrome {
  public static void main(String[] args) {
    String str = "hellolleh";

    System.out.println(check(str));
  }

  static boolean help(char[] str, int l, int r) {
    if (l >= r) {
      return true;
    }

    if (str[l] != str[r]) {
      return false;
    }

    return (help(str, l + 1, r - 1));
  }

  static boolean check(String str) {
    char[] arr = str.toCharArray();

    return (help(arr, 0, arr.length - 1));

  }
}
