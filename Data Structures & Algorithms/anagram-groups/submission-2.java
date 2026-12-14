class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> result = new HashMap<>();

        for (String word : strs) {
            String key = key(word);

            result.computeIfAbsent(key, k -> new ArrayList<>())
                  .add(word);
        }

        return new ArrayList<>(result.values());
    }

    public String key(String str) {
        int[] count = new int[26];

        for (char c : str.toCharArray()) {
            count[c - 'a']++;
        }

        return Arrays.toString(count);
    }
}