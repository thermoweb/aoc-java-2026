package org.thermoweb.aoc.days;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

@DaySolver(1)
public class Day1 implements Day {
    @Override
    public Optional<BigInteger> partOne(String input) {
        HashMap<String, Integer> result = new HashMap<>();

        Arrays.stream(input.split("\n"))
                .filter(l -> !l.isEmpty())
                .forEach(l -> result.merge(l, 1, Integer::sum));
        Integer reduce = result.entrySet()
                .stream()
                .sorted((o1, o2) -> o2.getValue().compareTo(o1.getValue()))
                .peek(System.out::println)
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::new)
                .reduce(1, (i1, i2) -> i1 * i2);

        return Optional.of(new BigInteger(String.valueOf(reduce)));
    }

    @Override
    public Optional<BigInteger> partTwo(String input) {
        HashMap<String, Integer> result = new HashMap<>();

        Arrays.stream(input.split("\n"))
                .filter(l -> !l.isEmpty())
                .forEach(l -> result.merge(l, 1, Integer::sum));
        Integer reduce = result.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Integer::new)
                .reduce(1, (i1, i2) -> i1 * i2);

        return Optional.of(new BigInteger(String.valueOf(reduce)));
    }
}
