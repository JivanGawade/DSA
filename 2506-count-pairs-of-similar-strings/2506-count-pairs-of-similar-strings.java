class Solution {
    public int similarPairs(String[] words) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int pairs = 0;

        for (String word : words) {
            int mask = 0;
            for (int i = 0; i < word.length(); i++) {
                mask |= (1 << (word.charAt(i) - 'a'));
            }
            int freq = map.getOrDefault(mask, 0);
            pairs += freq;
            map.put(mask, freq + 1);
        }

        return pairs;
    }
}