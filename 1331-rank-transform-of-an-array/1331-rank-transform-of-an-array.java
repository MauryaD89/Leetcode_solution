class Solution {
    public int[] arrayRankTransform(int[] arr) {
       HashMap<Integer,Integer> map=new HashMap<>();
       int[] a=new int[arr.length];
       for(int i=0;i<a.length;i++){
        a[i]=arr[i];
       }

       Arrays.sort(a);

       int rank=1;
       for(int i=0;i<a.length;i++){
        if(!map.containsKey(a[i])){
            map.put(a[i],rank);
            rank++;
        }
       }
       int[] ans=new int[a.length];

       for(int i=0;i<ans.length;i++){
        ans[i]=map.get(arr[i]);
       }
       return ans;
    }
}