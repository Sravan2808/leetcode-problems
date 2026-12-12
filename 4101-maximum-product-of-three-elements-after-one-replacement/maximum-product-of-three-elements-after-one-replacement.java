class Solution {
    public long maxProduct(int[] nums) {
        long maxi = Integer.MIN_VALUE;
        long secondMaxi = Integer.MIN_VALUE;
        for(int x : nums){
            long val = (long)Math.abs(x);
            if(val>maxi){
                secondMaxi = maxi;
                maxi = val;
            }else if(val>secondMaxi){
                secondMaxi = val;
            }
        }
        return maxi*secondMaxi*(long)1e5;
    }
}