class Solution {
    public int longestConsecutive(int[] nums) {
        
        Set<Integer> set = new HashSet<>();

        for(int i = 0 ; i < nums.length ; i++){
            set.add(nums[i]);
        }


        int longest = 0;
        
        for(int num : set){

            if(!set.contains(num-1)){
                
                int count = 1;
                int currentNum = num;

                while(set.contains(currentNum+1)){
                    count++;
                    currentNum +=1;
                }

                longest = Math.max(count,longest);
            }
        }

        return longest;

    }
}



