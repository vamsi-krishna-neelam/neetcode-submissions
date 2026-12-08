class Solution {
    public int[] twoSum(int[] numbers, int target) {
    // tc -> O(n^2) -> Brute Force Approach
    // sc -> O(1)
    //   for(int i=0;i<numbers.length;i++){
    //     for(int j=i+1;j<numbers.length;j++){
    //         if(numbers[i] + numbers[j] == target) return new int[]{i+1,j+1};
    //     }
    //   }  
    //   return new int[]{0,0};

    // tc -> O(n) -> Hashmap appraoch
    // sc -> O(N)
    Map<Integer,Integer> hm = new HashMap<>();
    for(int i=0;i<numbers.length;i++){
        int dif = target - numbers[i]; 
            if(hm.containsKey(numbers[i])) return new int[]{hm.get(numbers[i])+1,i+1};
      hm.put(dif,i);

        }
    
    return new int[]{0,0};
    }
}
