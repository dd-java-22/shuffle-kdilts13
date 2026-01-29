package edu.cnm.deepdive;

import java.util.Arrays;
import java.util.random.RandomGenerator;
import java.util.stream.IntStream;

public class Main {

  static void main() {
    int[] deck = IntStream.rangeClosed(1, 52).toArray();

    IO.println("Before: " + Arrays.toString(deck));

    Shuffler shuffler = new Shuffler(RandomGenerator.getDefault());

    shuffler.shuffle(deck);

    IO.println(" After: " + Arrays.toString(deck));
  }
}
