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
//Sorting + Min Heap
class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals.isEmpty()){
            return 0;
        }

        //sort the meetings by start time
        intervals.sort((a,b)->Integer.compare(a.start,b.start));

        //min heap stores ending time
        PriorityQueue<Integer> minHeap=new PriorityQueue<>();
        int maxTime=0;

        for(Interval meetings:intervals){
            while(!minHeap.isEmpty() && minHeap.peek()<=meetings.start){
                minHeap.poll();
            }
            //allocate a room for  the current meeting
            minHeap.offer(meetings.end);

            maxTime=Math.max(maxTime,minHeap.size());
        }
        return maxTime;
    }
}
