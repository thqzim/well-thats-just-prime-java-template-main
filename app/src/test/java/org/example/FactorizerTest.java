package org.example;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FactorizerTest {
  @Test
  void itReturnsAnEmptyListForZero() {
    Factorizer factorizer = new Factorizer();
    assertEquals(factorizer.primeFactors(0), new ArrayList<Integer>());
  }

  @Test
  void itReturnsAnEmptyListForOne() {
    Factorizer factorizer = new Factorizer();
    assertEquals(new ArrayList<Integer>(), factorizer.primeFactors(1));
  }

  @Test
  void itFactorsAPrimeNumber() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(17);
    assertEquals(expected, factorizer.primeFactors(17));
  }

  @Test
  void itFactorsACompositeNumber() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(3);
    expected.add(3);
    assertEquals(expected, factorizer.primeFactors(9));
  }

  @Test
  void itFactorsAnotherCompositeNumber() {
    Factorizer factorizer = new Factorizer();
    ArrayList<Integer> expected = new ArrayList<>();
    expected.add(2);
    expected.add(5);
    assertEquals(expected, factorizer.primeFactors(10));
  }
}
