class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        for (int i=0;i<nums.length-1;i++){
            for (int j=0;j<nums.length-i-1;j++){
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
            }
        }}
        List<List<Integer>> list = new ArrayList<>();
        for (int j=0;j<nums.length;j++){
            if (j!=0 && nums[j]==nums[j-1]){
                continue;
            }
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=j+1;i<nums.length;i++){
            int goal = -nums[j]-nums[i];
            if (map.containsKey(goal)){
                list.add(Arrays.asList(nums[j], goal,nums[i]));
                while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
    i++;
}
            } else {
                map.put(nums[i], i);
            }
        }
        }
        return list;
    }
}