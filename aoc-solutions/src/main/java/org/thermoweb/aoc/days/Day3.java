package org.thermoweb.aoc.days;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

@DaySolver(3)
public class Day3 implements Day {
    @Override
    public Optional<BigInteger> partOne(String input) {
        String[] lines = input.split("\n");
        char[][] forest = input.lines().map(String::toCharArray).toArray(char[][]::new);
        int squares = 0;

        for (int i = 0; i < lines.length; i++) {
            char[] columns = lines[i].toCharArray();
            List<Integer> trees = getAllTrees(columns);
            List<TreePair> allTreesPair = getAllTreesPair(trees);

            for (TreePair pair : allTreesPair) {
                int distance = pair.right - pair.left;
                int lineIndex = i + distance;
                //check1
                boolean hasTree = lineIndex < forest.length && forest[lineIndex][pair.left] == '#';

                //check2
                boolean hasTree2 = lineIndex < forest.length && forest[lineIndex][pair.right] == '#';
                if (hasTree && hasTree2) {
                    squares++;
                }
            }
        }
        return Optional.of(BigInteger.valueOf(squares));
    }

    private List<Integer> getAllTrees(char... columns) {
        List<Integer> trees = new ArrayList<>();
        for (int i = 0; i < columns.length; i++) {
            if (columns[i] == '#') {
                trees.add(i);
            }
        }
        return trees;
    }

    private List<TreePair> getAllTreesPair(List<Integer> trees) {
        List<TreePair> result = new ArrayList<>();

        for (int i = 0; i < trees.size(); i++) {
            Integer currentTree = trees.get(i);
            for (Integer anotherTree : trees.subList(i + 1, trees.size())) {
                result.add(new TreePair(currentTree, anotherTree));
            }
        }
        return result;
    }

    record TreePair(Integer left, Integer right) {

    }

    @Override
    public Optional<BigInteger> partTwo(String input) {
        List<Tree> allTrees = getAllTreesCoord(input);
        HashSet<Tree> forest = new HashSet<>(allTrees);

        long count = 0;

        for (Tree a : allTrees) {
            for (Tree b : allTrees) {
                // calcul vecteur
                int dx = b.x - a.x;
                int dy = b.y - a.y;
                if (dx <= 0 || dy < 0) continue;
                if (forest.contains(new Tree(a.x - dy, a.y + dx))
                        && forest.contains(new Tree(b.x - dy, b.y + dx))) {
                    count++;
                }
            }
        }

        return Optional.of(BigInteger.valueOf(count));
    }

    private List<Tree> getAllTreesCoord(String input) {
        ArrayList<Tree> trees = new ArrayList<>();
        String[] lines = input.split("\n");
        for (int i = 0; i < lines.length; i++) {
            char[] columns = lines[i].toCharArray();
            for (int j = 0; j < columns.length; j++) {
                if (columns[j] == '#') {
                    trees.add(new Tree(i, j));
                }
            }
        }
        return trees;
    }

    record Tree(Integer x, Integer y) {

    }
}
