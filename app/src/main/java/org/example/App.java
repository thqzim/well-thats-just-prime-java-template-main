package org.example;

import java.util.ArrayList;

public class App {
  public static void main(String[] args) {
      Factorizer factorizer = new Factorizer();

      ArrayList<Integer> result = factorizer.primeFactors(90);
      System.out.println("Prime factors of 90: " + result);
  }
}
