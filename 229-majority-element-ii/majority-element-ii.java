class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length/3;
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> dict = new HashMap<>();
        for (int ch:nums){
            if (dict.containsKey(ch)){
                dict.put(ch, dict.get(ch)+1);
            } else {
                dict.put(ch, 1);
            }
        }
        for (int ch:dict.keySet()){
            if (dict.get(ch)>n){
                list.add(ch);
            }
        }
        return list;
    }
}