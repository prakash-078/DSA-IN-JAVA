class Solution {
    public List<List<Integer>> subsets(int[] nums) {
     List<List<Integer>> result=new ArrayList<>();
     Arrays.sort(nums);
     generate(0,nums,result,new ArrayList<>());
     return result;
    }

    public static void generate(int index,int[] nums,List<List<Integer>> result,List<Integer> list)
    {
        if(index==nums.length)
        {
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        generate(index+1,nums,result,list);
        list.remove(list.size()-1);
        generate(index+1,nums,result,list);
    }
}