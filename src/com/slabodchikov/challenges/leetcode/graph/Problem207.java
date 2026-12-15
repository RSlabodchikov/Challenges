package com.slabodchikov.challenges.leetcode.graph;

import java.util.*;

/**
 * @author Roman Slabodchikov
 * @see <a href="https://leetcode.com/problems/course-schedule">Problem 207</a>
 */
public class Problem207 {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> dependenciesMap = collectDependencies(numCourses, prerequisites);
        for (int i = 0; i < numCourses; i++) {
            if (!dfs(new HashSet<>(), i, dependenciesMap)) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(Set<Integer> dependencies, int n, Map<Integer, List<Integer>> prerequisitesMap) {
        if (!prerequisitesMap.containsKey(n)) {
            return true;
        }
        if (dependencies.contains(n)) {
            return false;
        }
        dependencies.add(n);
        for (int nested : prerequisitesMap.get(n)) {
            if (!dfs(dependencies, nested, prerequisitesMap)) {
                return false;
            }
        }
        prerequisitesMap.remove(n);
        return true;
    }

    private static Map<Integer, List<Integer>> collectDependencies(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> prerequisiteMap = new HashMap<>(numCourses);
        for (int[] prerequisite : prerequisites) {
            prerequisiteMap.compute(prerequisite[0], (k, v) -> {
                List<Integer> currentPrerequisites = v;
                if (currentPrerequisites == null) {
                    currentPrerequisites = new ArrayList<>();
                }
                currentPrerequisites.add(prerequisite[1]);
                return currentPrerequisites;
            });
        }
        return prerequisiteMap;
    }

    static void main() {
        Problem207 problem207 = new Problem207();
        IO.println(
                problem207.canFinish(4,
                        new int[][]{{0, 1}, {1, 3}, {3, 1}, {3, 2}}
                )
        );
        IO.println(
                problem207.canFinish(2,
                        new int[][]{{1, 0}, {0, 1}}
                )
        );
        IO.println(
                problem207.canFinish(2,
                        new int[][]{{1, 0}}
                )
        );
        IO.println(
                problem207.canFinish(3,
                        new int[][]{{0, 1}, {0, 2}, {1, 2}}
                )
        );
    }
}
