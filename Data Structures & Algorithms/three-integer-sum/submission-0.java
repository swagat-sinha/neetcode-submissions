class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int a = nums[i];
            if(a > 0){
                break; //remaining all numbers are positive
            }
        
            int l = i +1;
            int r = n-1;

            while(l<r){
                int threeSum = a + nums[l] + nums[r];

                if(threeSum>0){
                    r--;
                } 
                else if (threeSum<0){
                    l++;
                }
                else{
                    List<Integer> triplet = Arrays.asList(a,nums[l],nums[r]);
                    res.add(triplet);
                    l++;
                    r--;

                    while(l<r && nums[l]== nums[l-1]){
                        l++;
                    }
                }
            }
        }
        return res;
    }
}
