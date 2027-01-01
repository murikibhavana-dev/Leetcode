class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        List<Integer> list=new ArrayList<>();
        for(int i:nums){
            int count=map.getOrDefault(i,0)+1;
            if(count==(n/3)+1){
                list.add(i);
            }
            map.put(i,count);
        }
        return list;
    }
}