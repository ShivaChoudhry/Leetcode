import java.util.*;
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> list = new ArrayList<>();
        int start1 = intervals[0][0];
        int end1 = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= end1) {
                end1 = Math.max(end1, intervals[i][1]);
            } else {
                list.add(new int[]{start1, end1});
                start1 = intervals[i][0];
                end1 = intervals[i][1];
            }
        }

        list.add(new int[]{start1, end1});
        return list.toArray(new int[list.size()][]);
    }
}