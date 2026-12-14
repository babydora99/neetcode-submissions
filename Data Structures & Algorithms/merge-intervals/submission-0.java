//sort+Greedy
class Solution {
    public int[][] merge(int[][] intervals) {
        //sort the intervals
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> res=new ArrayList<>();

        for(int[] interval:intervals){
            //res is empty or non overlapping
            if(res.isEmpty()||interval[0]>res.get(res.size()-1)[1]){
                res.add(interval);
            }else{
                //merge overlapping intervals
                int[] last=res.get(res.size()-1);
                last[1]=Math.max(last[1],interval[1]);
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
