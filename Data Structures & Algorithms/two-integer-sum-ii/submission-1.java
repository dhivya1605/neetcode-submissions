class Solution {
    public int[] twoSum(int[] nums, int target) {
        int res[] = new int[2];
        int  i = 0, j = nums.length-1;
        while(i<j){
            if(nums[j] + nums[i]  == target){
                res[0] = i+1;
                res[1] = j+1;
                return res;
            }
            else if(nums[j] + nums[i]  > target){
                j--;
            }
            else if(nums[j] + nums[i]  < target){
                i++;
            }
        }
        return res;

    }
}
