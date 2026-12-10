class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int oldval=op[0];
            int newval=op[1];
            int idx=map.get(oldval);
            nums[idx]=newval;
            map.remove(oldval);
            map.put(newval,idx);
        }
        return nums;
    }
}