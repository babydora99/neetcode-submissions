//Greedy + Sorting
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));

        int remove=0;
        int prevEnd=intervals[0][1];

        for(int i=01;i<intervals.length;i++){
            if(intervals[i][0]<prevEnd){
                remove++;
            }else{
                prevEnd=intervals[i][1];
            }
        }
        return remove;
    }
}
