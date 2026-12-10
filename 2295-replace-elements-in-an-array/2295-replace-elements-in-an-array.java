class Solution {
  public int  help(int[] nums,int target){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target) return i;
        }
        return -1;
    }
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
          int target=operations[i][0];
          int replace=operations[i][1];
          int idx=map.get(target);
          nums[idx]=operations[i][1];
          map.remove(target);
          map.put(replace,idx);
        }
        return nums;
    }
}