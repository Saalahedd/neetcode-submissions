class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] output = new int[2];
        ArrayList list = new ArrayList<>(nums.length);
        for (int i = 0; i< nums.length; i++){
            list.add(target-nums[i]);
        }

        for(int i = 0; i< nums.length; i++){
            if (list.contains(nums[i])){
                output[1]= i;
                output[0]=list.indexOf(nums[i]);
            }
        }
        return output;

        
    }
}
