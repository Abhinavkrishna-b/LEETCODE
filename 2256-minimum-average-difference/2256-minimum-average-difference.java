class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for(int num : nums){
            sum += num;
        }
        int minIndex = -1;
        long minDiff = Long.MAX_VALUE;
        long s1 = 0;
        for(int i=0;i<nums.length;i++){
            s1 += nums[i];
            int c1 = i+1;
            int c2 = nums.length-i-1;
            long s2 = sum - s1;
            long val1 = (c1 > 0) ? s1/c1 : 0;
            long val2 = (c2 > 0) ? s2/c2 : 0;
            long res = Math.abs( val1 - val2);
            if(minDiff > res){
                minIndex = i;
                minDiff = res;
            }
        }
        return minIndex;
    }
}
//Time- O(n)
//Space- O(1)