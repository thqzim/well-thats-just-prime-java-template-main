package org.example;

import java.util.ArrayList;

public class Factorizer {
  public ArrayList<Integer> primeFactors(Integer n) {
      ArrayList<Integer> factors = new ArrayList<>();

      if (n == null || n <= 1) {
          return factors;
      }

      int value = n;

      while (value % 2 == 0) {
          factors.add(2);
          value /= 2; 
      }

      int divisor = 3;
      while (divisor * divisor <= value) {
          while (value % divisor == 0) {
              factors.add(divisor);
              value /= divisor;
          }
          divisor += 2;
      }

      if (value > 1) {
          factors.add(value);
      }

      return factors;
  }
}
