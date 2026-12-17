/*
 * Problem : Insert interval into a sorted, non-overlapping list and merge
 * Pattern : Before / overlapping / after, with early return once an interval starts after the new one ends
 * Time    : O(n)   Space: O(n) for output
 * Edge    : empty list, before all, after all, swallows all, touching endpoints
 * Mistakes: typo "pulic" (three times); merge[][] instead of int[]; missing ")" on Math.min/max;
 *           returned the list without toArray; no import for ArrayList
 */

import java.util.*;

public int[][] insertInterval(int[][] intervals, int[] newInterval) {
    int left = newInterval[0];
    int right = newInterval[1];
    List<int[]> result = new ArrayList<>();

    for (int i = 0; i < intervals.length; i++) {
        if (intervals[i][1] < left) {
            // entirely before the new interval
            result.add(intervals[i]);
        } else if (intervals[i][0] > right) {
            // entirely after: everything from here on stays unchanged
            result.add(new int[]{left, right});
            for (int j = i; j < intervals.length; j++) {
                result.add(intervals[j]);
            }
            return result.toArray(new int[result.size()][]);
        } else {
            // overlapping: absorb it
            left = Math.min(left, intervals[i][0]);
            right = Math.max(right, intervals[i][1]);
        }
    }

    result.add(new int[]{left, right});
    return result.toArray(new int[result.size()][]);
}
