class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        Stack<Integer> small = new Stack<>();
        Stack<Integer> large = new Stack<>();
        for(int j = 0; j < nums.length; j++){
            small.push(nums[j]);
            large.push(nums[j]);
            for(int i = j; i < nums.length; i++){
                if(small.peek() > nums[i]){
                    int secondOne = small.pop();
                    if(large.peek() < secondOne){
                        large.pop();
                        large.push(secondOne);
                    }
                    small.push(nums[i]);
                }
                else{
                    if(large.peek() < nums[i]){
                        large.pop();
                        large.push(nums[i]);
                    }
                }
                sum += (large.peek() - small.peek());
            }
            while(!small.isEmpty()){
                small.pop();
            }
            while(!large.isEmpty()){
                large.pop();
            }
        }
        return sum;
    }
}