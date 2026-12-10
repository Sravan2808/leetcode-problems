class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) map.put(nums[i],i);

        for(int i=0;i<operations.length;i++){
            int x = operations[i][0];
            int y = operations[i][1];

            int index = map.get(x);
            nums[index] = y;
            map.remove(x);
            map.put(y,index);
        }
        return nums;
    }
}