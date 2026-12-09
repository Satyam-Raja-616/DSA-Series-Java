package maths.sieve_of_eratosthenes;

import java.util.ArrayList;

public class AllPrime {
  public static void main(String[] args) {
    int n = 7;

    System.out.println(allPrime(n));
  }

  static ArrayList<Integer> allPrime(int n) {
    return (addP(n, new ArrayList<>()));
  }

  static ArrayList<Integer> addP(int n, ArrayList<Integer> nums) {
    for (int i = 1; i <= n; i++) {
      if (check(i)) {
        nums.add(i);
      }
    }

    return nums;
  }

  static boolean check(int n) {
    if (n <= 1) {
      return false;
    }

    return help(n, 2);
  }

  static boolean help(int n, int i) {
    if (i * i > n) {
      return true;
    }

    if (n % i == 0) {
      return false;
    }

    return (help(n, i + 1));
  }
}
