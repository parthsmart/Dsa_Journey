class Solution {
    public boolean checkIfExist(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr){
            if (map.containsKey(num*2) || (num%2==0 && map.containsKey(num/2))){
                return true;
            } else {
                map.put(num, 1);
            }
        }
        return false;
    }
}