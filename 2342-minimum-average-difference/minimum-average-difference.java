class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] postfix = new long[n];
        prefix[0] = nums[0];
        postfix[n - 1] = nums[n - 1];
        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i - 1] + nums[i];
            postfix[n - i - 1] = postfix[n - i] + nums[n - i - 1];
        }
        long small = Long.MAX_VALUE;
        int index = 0;
        for(int i = 0; i < n; i++){
            long num;
            if(i < n - 1){
                long left = prefix[i] / (i + 1);
                long right = (postfix[i] - nums[i]) / (n - i - 1);
                num = Math.abs(left - right);
            }
            else{
                num = Math.abs((prefix[i] / (i + 1)));
            }
            
            if(num < small){
                small = num;
                index = i;
            }
        }
        return index;
    }
}