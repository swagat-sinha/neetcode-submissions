class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> frequency = new HashMap<>();
        for(int num : nums){
            frequency.put(num,frequency.getOrDefault(num,0)+1);
        }

        List<Integer> elements = new ArrayList<>(frequency.keySet());
        elements.sort( (a,b) -> frequency.get(b) - frequency.get(a) );

        int[] result = new int[k];

        for(int i=0;i<k;i++){
            result[i]=elements.get(i);
        }
        return result;
    }
}
