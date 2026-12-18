//Sorting + Min Heap
class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        int[][] sortedQueries=new int[queries.length][2];

        for(int i=0;i<queries.length;i++){
            sortedQueries[i][0]=queries[i];
            sortedQueries[i][1]=i;    
        }        
        Arrays.sort(sortedQueries,(a,b)->Integer.compare(a[0],b[0]));

        PriorityQueue<int[]> minHeap=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));

        int[] res=new int[queries.length];
        int j=0;
        for(int[] query:sortedQueries){
            int q=query[0];
            int originalIndex=query[1];

            while(j<intervals.length && intervals[j][0]<=q){

                int left=intervals[j][0];
                int right=intervals[j][1];

                int len=right-left+1;

                minHeap.offer(new int[]{len,right});

                j++;
            }
            while(!minHeap.isEmpty() && minHeap.peek()[1]<q){
                minHeap.poll();
            }
            if(minHeap.isEmpty()){
                res[originalIndex]=-1;
            }else{
                res[originalIndex]=minHeap.peek()[0];
            }
        }
        return res;
    }
}
