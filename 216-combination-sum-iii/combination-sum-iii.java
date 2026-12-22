class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result=new ArrayList<>();
        int[] arr={1,2,3,4,5,6,7,8,9};
        generate(0,k,n,result,new ArrayList<>(),arr);
        return result;
    }

    public static void generate(int index,int k,int n,List<List<Integer>> result,List<Integer> list,int[] arr)
    {
        if(list.size()==k)
        {  int sum=0;
           for(int a:list)
           {
              sum+=a;
           }
           if(n==sum)
           {
             result.add(new ArrayList<>(list));
            
           }
           return;
        }
        for(int i=index;i<arr.length;i++)
        {  
            list.add(arr[i]);
            generate(i+1,k,n,result,list,arr);
            list.remove(list.size()-1);
            
        }
         
        
    }
}