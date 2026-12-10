class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) map.put(nums[i],i);

        for(int i=0;i<operations.length;i++){
            int x = operations[i][0];
            int y = operations[i][1];

            // Old Index
            int index = map.get(x);
            nums[index] = y;
            // Remove Old Index
            map.remove(x);
            // Add New Index
            map.put(y,index);
        }
        return nums;
    }
}