class Solution {
    public int trap(int[] height) {
        int res=0;
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];
        leftMax[0] = height[0];
        int leftMaxSoFar = leftMax[0];
        for(int i=1;i<n;i++){
            leftMaxSoFar=Math.max(leftMaxSoFar,height[i]);
            leftMax[i] = leftMaxSoFar;
        }
            rightMax[n-1]=height[n-1];
            int rightMaxSoFar = rightMax[n-1];
          for(int i=n-2;i>=0;i--){
            rightMaxSoFar=Math.max(rightMaxSoFar,height[i]);
            rightMax[i] = rightMaxSoFar;
        }

        for(int i=0;i<n;i++){
            res+= Math.min(leftMax[i],rightMax[i]) - height[i];
        }

        return res;
    }
}
