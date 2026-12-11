package org.thermoweb.aoc.days;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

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
//            System.out.println(allTreesPair);

            for (TreePair pair : allTreesPair) {
                int distance = pair.right - pair.left;
                int lineIndex = i + distance;
                //check1
                boolean hasTree = lineIndex < forest.length && forest[lineIndex][pair.left] == '#';

                //check2
                boolean hasTree2 = lineIndex < forest.length && forest[lineIndex][pair.right] == '#';
                if (hasTree && hasTree2) {
                    squares++;
//                    System.out.println("jai un carré !");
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
        // get trees coords
        List<Tree> forest = getAllTreesCoord(input);
//        System.out.println(forest);
        // get all distances
        Map<Tree, List<TreeDistance>> allDistances = getAllDistances(forest);
        // distances égales

        System.out.println(allDistances.entrySet().stream().findFirst());
        // solve, easy !

        return Optional.empty();
    }

    private Map<Tree, List<TreeDistance>> getAllDistances(List<Tree> forest) {
        Map<Tree, List<TreeDistance>> distances = new HashMap<>();

        for (Tree tree : forest) {
            List<TreeDistance> d = new ArrayList<>();
            forest.subList(forest.indexOf(tree) + 1, forest.size())
                    .forEach(
                    t -> d.add(new TreeDistance(t, getDistance(tree, t)))
            );
            distances.put(tree, d);
        }

        return distances;
    }

    double getDistance(Tree one, Tree two) {
        // v[(x2-x1)²+(y2-y1)²]
        return sqrt(pow(two.x - one.x, 2) + pow(two.y - one.y, 2));
    }

    record TreeDistance(Tree tree, Double distance) {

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
