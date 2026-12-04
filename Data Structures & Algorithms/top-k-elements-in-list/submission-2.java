class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            int num = entry.getKey();
            int count = entry.getValue();
            buckets.get(count).add(num);
        }
        int[] result = new int[k];
        int index = 0;
        for (int i = nums.length; i >= 1; i--) {
            for (int num : buckets.get(i)) {
                result[index] = num;
                index++;

                if (index == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
