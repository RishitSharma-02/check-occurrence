class Solution {
       static int [] occurrencesOfElement(int[] nums, int[] queries, int x){
        int one =1;
        HashMap<Integer , Integer> match = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();

       for(int i =0 ; i< nums.length ; i++){
           if(nums[i] == x){
               match.put(one++ , i);
           }
       }
       for(int i = 0 ; i<queries.length ; i++){
           if(match.containsKey(queries[i])){
               int res = match.get(queries[i]);
               result.add(res);
           }
           else {
               result.add(-1);
           }
           
       }
       int [] arr = new int[result.size()];
       for(int i= 0 ; i<result.size() ; i++){
        arr[i] = result.get(i);
       }
       return arr;

    }
}
