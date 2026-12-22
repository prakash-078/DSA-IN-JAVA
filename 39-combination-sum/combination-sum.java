class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result=new ArrayList<>();
        generate(0,candidates,target,result,new ArrayList<>());
        return result;
    }
    public static void generate(int index,int[] arr,int target,List<List<Integer>> result,List<Integer> list)
    {
        if(target==0)
        {
            result.add(new ArrayList<>(list));
            return;
        }
        if(target<0)
        {
            return;
        }
        for(int i=index;i<arr.length;i++)
        {
            list.add(arr[i]);
            generate(i,arr,target-arr[i],result,list);
            list.remove(list.size()-1);
        }
    }
}