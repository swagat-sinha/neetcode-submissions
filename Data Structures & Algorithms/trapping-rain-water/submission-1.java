class Solution {
    public int trap(int[] height) {
      Stack<Integer> st = new Stack<>();
      int res =0;
      int n = height.length;

      for(int i=0;i<n;i++){
        while(!st.isEmpty() && height[i] >= height[st.peek()]){
            int mid = height[st.pop()];

            if(!st.isEmpty()){
                int right = height[i];
                int left = height[st.peek()];
                int h = Math.min(right,left) -mid;
                int width = i-st.peek()-1;
                res+=h*width;
            }
        }
        st.push(i);
      }  
      return res;
    }
}
