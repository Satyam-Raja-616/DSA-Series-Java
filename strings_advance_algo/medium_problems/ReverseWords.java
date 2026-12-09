package strings_advance_algo.medium_problems;

public class ReverseWords {
  public static void main(String[] args) {
    
  }

  static String rev(String str) {
    StringBuilder nS = new StringBuilder();

    int i = str.length() - 1;

    while (i >= 0) {
      while(i >= 0 && str.charAt(i) == ' ') {
        i--;
      }

      if (i < 0) break;

      int e = i;

      while (i >= 0 && str.charAt(i) != 0) {
        i--;
      }

      if (nS.length() > 0) {
        nS.append(' '); 
      }

      nS.append(str, i + 1, e +1);
    }

    return nS.toString();
  }
}
