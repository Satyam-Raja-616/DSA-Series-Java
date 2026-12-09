package binary_search.on_answers;

public class SqrtNo {
  public static void main(String[] args) {
    int n = 8;

    System.out.println(find(n));
  }

  static int find(int n) {
    int s = 1;

    int e = n;

    while (s <= e) {
      int m = s + (e - s) / 2;
      long sq = (long) m * m;

      if (sq == n) {
        return m;
      }

      else if (sq > n) {
        e = m - 1;
      }

      else {
        s = m + 1;
      }
    }

    return e;
  }
}
