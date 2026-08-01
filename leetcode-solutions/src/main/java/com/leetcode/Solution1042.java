package com.leetcode;

import java.util.*;

public class Solution1042 {
    public int[] gardenNoAdj(int n, int[][] paths) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        for (int[] path : paths) {
            int x = path[0] - 1, y = path[1] - 1;
            graph.get(x).add(y);
            graph.get(y).add(x);
        }

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            boolean[] used = new boolean[5];
            for (int neighbor : graph.get(i)) {
                if (result[neighbor] != 0) {
                    used[result[neighbor]] = true;
                }
            }
            for (int flower = 1; flower <= 4; flower++) {
                if (!used[flower]) {
                    result[i] = flower;
                    break;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Solution1042 sol = new Solution1042();
        int[][] paths = {{1, 2}, {2, 3}, {3, 1}};
        System.out.println(Arrays.toString(sol.gardenNoAdj(3, paths)));
    }
}