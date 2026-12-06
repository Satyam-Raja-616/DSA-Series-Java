package beginner_prblms.basic_strings;

public class Palindrome {
  public static void main(String[] args) {
    String str = "mom";

    StringBuilder nS = new StringBuilder();

    for (int i = str.length() - 1; i >= 0; i--) {
      nS.append(str.charAt(i));
    }

    if (str.equals(nS.toString())) {
      System.out.println("palindrome");
    }

    else {
      System.out.println("not palindrome");
    }
  }
}
