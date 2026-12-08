class Solution {
    public int majorityElement(int[] nums) {
        int c=0;
        int i = nums[0]; 
        for(int num : nums){
            if(c == 0){
                i=num;
                }
                if(num == i){
                    c++;
                }
                else{
                    c--;
                }
        }
        return i;
    }
}