//Greedy + Maximum Reach
class Solution {
    public boolean canJump(int[] nums) {
        int maxReach=0;

        for(int i=0;i<nums.length;i++){
            //curr index is reachable
            if(i>maxReach){
                return false;
            }
            maxReach=Math.max(maxReach,i+nums[i]);

            //last index is reachable
            if(maxReach>=nums.length-1){
                return true;
            }
        }
        return true;
    }
}
