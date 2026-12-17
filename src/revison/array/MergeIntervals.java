/*
 * Problem : Merge overlapping intervals
 * Pattern : Sort by start, then extend the current end
 * Time    : O(n log n)   Space: O(n) for output
 * Edge    : single, touching, contained, duplicates, unsorted
 * Mistakes: `;;` in the for header; toArray() without an argument;
 *           redundant Math.min on start
 */
import java.util.*;

public int[][] mergeIntervals(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

    List<int[]> merged = new ArrayList<>();
    int start = intervals[0][0];
    int end = intervals[0][1];

    for (int i = 1; i < intervals.length; i++) {
        if (intervals[i][0] > end) {
            merged.add(new int[]{start, end});
            start = intervals[i][0];
            end = intervals[i][1];
        } else {
            end = Math.max(end, intervals[i][1]);
        }
    }
    merged.add(new int[]{start, end});
    return merged.toArray(new int[merged.size()][]);
}
