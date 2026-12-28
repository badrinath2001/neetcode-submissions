/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        //sort the intervals
        intervals.sort((a,b) -> Integer.compare(a.start, b.start));
        //PriorityQueue
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(Interval x : intervals){
            if(!pq.isEmpty() && pq.peek() <= x.start){
                pq.poll();
            }
            pq.offer(x.end);
        }
        return pq.size();
    }
}
