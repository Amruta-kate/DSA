class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer>set=new HashSet<>();
        int count=0;
        int allcount=0;
       for(int i=0;i<nums.length;i++){
        set.add(nums[i]);
       }

   for(int num:set){
    if(!set.contains(num-1)){
        int current=num;
        count=1;
    
    while(set.contains(current+1)){
        count++;
       current++;
    }
    if(allcount<count){
        allcount=count;
    }
    }
   }
   return allcount;
    }
}