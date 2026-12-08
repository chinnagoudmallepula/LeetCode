class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums)
        {
            set.add(num);
        }
        int longest=0;
        for(int num:set)
        {
            if(!set.contains(num-1)){
                int CurrentNum=num;
                int count=1;
                while(set.contains(CurrentNum+1)){
                    CurrentNum++;
                    count++;
                }
                longest=Math.max(longest,count);
            }
        }
        return longest;
    }
}