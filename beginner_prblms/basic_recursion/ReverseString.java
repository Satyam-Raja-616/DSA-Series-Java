package beginner_prblms.basic_recursion;

public class ReverseString {
  public static void main(String[] args) {
    String str = "STRing";

    System.out.println(rev(str));
  }

  static void help(char[] str, int l, int r) {
    if (l >= r) {
      return;
    }

    char t = str[l];
    str[l] = str[r];
    str[r] = t;

    help(str, l + 1, r - 1);
  }

  static String rev(String str) {
    char[] arr = str.toCharArray();

    help(arr, 0, arr.length - 1);

    return new String(arr);
  }
}
