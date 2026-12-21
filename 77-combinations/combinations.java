class Solution {
    public List<List<Integer>> combine(int n, int k) {
       List<List<Integer>> result=new ArrayList<>();
       generate(1,n,k,result,new ArrayList<>());
       return result;
    }

    public static void generate(int index,int n,int k,List<List<Integer>> result,List<Integer> list)
    {
        if(list.size()==k)
        {
            result.add(new ArrayList<>(list));
            return;
        }
        for(int i=index;i<=n;i++)
        {
            list.add(i);
            generate(i+1,n,k,result,list);
            list.remove(list.size()-1);
        }
    }
}