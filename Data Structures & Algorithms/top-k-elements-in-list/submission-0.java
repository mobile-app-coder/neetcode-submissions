class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int i : nums) {
            frequency.merge(i, 1, Integer::sum);
        }

        return frequency.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue()
                        .reversed())
                .limit(k)
                .mapToInt(Map.Entry::getKey)
                .toArray();
    }
}