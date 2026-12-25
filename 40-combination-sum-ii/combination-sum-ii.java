class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result=new ArrayList<>();
        Arrays.sort(candidates);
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
        if(target<0 || index==arr.length)
        {
            return;
        }

        for(int i=index;i<arr.length;i++)
        {
            if(i>index && arr[i]==arr[i-1])
            {
                continue;
            }
            list.add(arr[i]);
            generate(i+1,arr,target-arr[i],result,list);
            list.remove(list.size()-1);
        }
    }
}