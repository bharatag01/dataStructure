/*
 * Problem : Meeting Rooms II (minimum rooms)
 * Pattern : Sort by start; min-heap of end times
 * Time    : O(n log n)   Space: O(n)
 * Edge    : touching meetings (<=), identical meetings, unsorted
 * Mistakes: tracked only one end time; room count never decreased;
 *           comparator used [0] and swapped args when I meant end time
 */

import java.util.*;

public int minMeetingRooms(int[][] intervals) {
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

    PriorityQueue<Integer> endTimes = new PriorityQueue<>();   // min-heap of end times
    for (int[] meeting : intervals) {
        if (!endTimes.isEmpty() && endTimes.peek() <= meeting[0]) {
            endTimes.poll();               // the earliest room is free: reuse it
        }
        endTimes.add(meeting[1]);          // this meeting now occupies a room
    }
    return endTimes.size();                // rooms in use at the end
}
