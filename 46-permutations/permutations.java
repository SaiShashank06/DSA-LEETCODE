class Solution {
    void solve(List<List<Integer>> ans,List<Integer> list,int idx,int[] nums){
       if(list.size()==nums.length){
       
            ans.add(new ArrayList<>(list));
            
        
        return;
       }
       else{
       for(int i=0;i<nums.length;i++){
        if(list.contains(nums[i])) continue;
        list.add(nums[i]);
        solve(ans,list,idx+1,nums);
        list.remove(list.size()-1);
        
       }
       }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans =new ArrayList<>();
        solve(ans,new ArrayList<>(),0,nums);
        return ans;

    }
}