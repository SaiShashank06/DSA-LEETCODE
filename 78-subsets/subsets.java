class Solution {
    


    void subsets(List<List<Integer>> ans,List<Integer> list ,int idx,int[] nums){
       if(idx==nums.length){
        ans.add(new ArrayList<>(list));
        return;
       }
        
       subsets(ans,list,idx+1, nums);
    
        
       list.add(nums[idx]);
       subsets(ans,list,idx+1, nums);
       list.remove(list.size()-1);


    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        subsets(ans,new ArrayList<Integer>(),0,nums);
        return  ans;
    }
}