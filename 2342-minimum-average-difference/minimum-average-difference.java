class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // TotalSum
        long totalSum = 0;
        for(int x : nums) totalSum+=x;

        long leftSum = 0;
        long rightSum = 0;

        int result = Integer.MAX_VALUE;
        int idx = -1;

        for(int i=0;i<n;i++){
            leftSum+=nums[i];
            rightSum=totalSum-leftSum;

            int n1 = i+1;
            int n2 = n-n1; //n1+n2 = n

            long leftAvg = leftSum/n1;
            long rightAvg = (i==n-1)?0:rightSum/n2;

            int diff = (int) Math.abs(leftAvg-rightAvg);
            if(result>diff){
                result = diff;
                idx = i;
            }
        }
        return idx;
    }
}