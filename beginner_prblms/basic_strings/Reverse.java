package beginner_prblms.basic_strings;

public class Reverse {
  public static void main(String[] args) {
    String str = "hehehaha";

    StringBuilder nS = new StringBuilder();

    for (int i = str.length() - 1; i >= 0; i--) {
      nS.append(str.charAt(i));
    }

    System.out.println(nS);
  }
}
