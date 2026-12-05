class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefixProduct = new int[n];
        int[] suffixProduct = new int[n];
        int product = 1;
        for (int i = 0; i < n; i++) {
           product = product * nums[i];
           prefixProduct[i]=product;
        }
        product =1;
        for(int j=n-1;j>=0;j--){
            product = product * nums[j];
            suffixProduct[j]=product;
        }
        int[] result = new int[n];
        result[n-1] = prefixProduct[n-2];
        for(int i=0;i<n-1;i++){
            if(i==0){
                result[i]= suffixProduct[i+1];
                continue;
            }
            if(i==n-1){
                result[i]= prefixProduct[i-1];
            }

            result[i] = prefixProduct[i-1] * suffixProduct[i+1];
        }
        return result;
    }
}
