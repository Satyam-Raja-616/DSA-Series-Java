package beginner_prblms.basic_hashing;

public class HighLowFreq {
  public static void main(String[] args) {
    int[] arr = {  1, 1, 2, 3, 3, 3, 4, 4, 4, 4 };

    int m = 0;
    int n = arr.length;

    for (int i = 0; i < arr.length; i++) {
      boolean seen = false;

      for (int k = 0; k < i; k++) {
        if (arr[k] == arr[i]) {
          seen = true;
          break;
        }
      }

      if (seen) {
        continue;
      }

      int c = 1;

      for (int j = i + 1; j < arr.length; j++) {
        if (arr[j] == arr[i]) {
          c++;
        }
      }

      if (c > m) {
        m = c;
      }

      if (c < n) {
        n = c;
      }
    }

    System.out.println(n + m);
  }
}
