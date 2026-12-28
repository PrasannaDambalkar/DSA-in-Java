// Title: Minimum Lights to Illuminate a Road
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/

        }

        temp = 0;

        for (int i = lights.length - 1; i >= 0; i--) {

            if (lights[i] > 0) {
                temp = Math.max(temp, lights[i]+1);
            }

            if (lights[i] == 0 && temp > 0) {
                lights[i] = -1;
            }

            if (temp > 0) {
                temp--;
            }

        }

