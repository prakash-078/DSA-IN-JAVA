class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        
        List<List<Integer>> result=new ArrayList<>();
        generate(1,k,n,result,new ArrayList<>());
        return result;
        
    }

    public static void generate(int index,int k,int n,List<List<Integer>> result,List<Integer> list)
    {
        if(list.size()==k)
        {
            int sum=0;
            for(int a:list)
            {
                sum+=a;
            }
            if(sum==n)
            {
                result.add(new ArrayList<>(list));
            }
            return;
        }
        for(int i=index;i<=9;i++)
        {
            list.add(i);
            generate(i+1,k,n,result,list);
            list.remove(list.size()-1);
        }
    }
}