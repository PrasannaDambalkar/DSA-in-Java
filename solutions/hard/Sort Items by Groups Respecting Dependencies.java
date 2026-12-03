// Title: Sort Items by Groups Respecting Dependencies
            // Difficulty: Hard
            // Language: Java
            // Link: https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/

            result.add(node);

            for (int nei : graph[node]) {
                indegree[nei]--;

                if (indegree[nei] == 0) {
                    q.offer(nei);
                }
            }
        }

        return result;
    }
}

