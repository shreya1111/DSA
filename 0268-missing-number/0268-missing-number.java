class Solution {
    public int missingNumber(int[] nums) {
        int n= nums.length;
        int expectedsum=n * (n + 1) / 2;
        int currentsum=0;
        for(int num : nums){
            currentsum+=num;
        }
        return expectedsum-currentsum;
    }
}