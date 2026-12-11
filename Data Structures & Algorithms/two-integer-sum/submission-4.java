class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        seen.put(nums[0], 0);
        for(int i  =1; i < nums.length;i++ ){

            int a = target - nums[i];
            if(seen.get(a) != null){
                return new int[]{seen.get(a), i};
            }else{
                seen.put(nums[i], i);
            }

        }
        return new int[0];
    }
}
