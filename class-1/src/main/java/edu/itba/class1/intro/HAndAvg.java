package edu.itba.class1.intro;

import java.util.Arrays;

public class HAndAvg {
    String averageAndHighestGrade(int[] grades) {
        if (grades == null || grades.length == 0) {
            return "A&H:0.0,0.0";
        }
        final double average = Arrays.stream(grades).average().orElse(0.0);
        final double highestGrade = Arrays.stream(grades).max().orElse(0);

        return "A&H:" + average + "," + highestGrade;
    }
}
