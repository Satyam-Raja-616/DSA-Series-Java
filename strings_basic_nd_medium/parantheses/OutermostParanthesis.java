package strings_basic_nd_medium.parantheses;

public class OutermostParanthesis {
  public static void main(String[] args) {
    String str = "()(())((()))";

    StringBuilder nS = new StringBuilder("");

    int c = 0;
    
    for (int i = 0; i < str.length(); i++) {
      char s = str.charAt(i);
      if (s == '(') {
        if (c > 0) {
          nS.append(s);
        }

        c++;
      }

      else {
        c--;

        if (c > 0) {
          nS.append(s);
        }
      }
    }

    System.out.println(nS.toString());
  }
}
