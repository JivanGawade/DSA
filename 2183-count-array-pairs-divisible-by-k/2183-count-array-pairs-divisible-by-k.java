class Solution {
    public long countPairs(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int ele : arr) {
            int g = gcd(ele, k);
            if (!map.containsKey(g)) map.put(g, 1);
            else map.put(g, map.get(g) + 1);
        }

        long pairs = 0;
        for (int ele : map.keySet()) {
            for (int ele2 : map.keySet()) {
                if (((long) ele * ele2) % k == 0) {
                    if (ele == ele2) {
                        long freq = map.get(ele);
                        pairs += freq * (freq - 1);
                    } else {
                        pairs += ((long) map.get(ele) * map.get(ele2));
                    }
                }
            }
        }

        pairs /= 2;
        return pairs;
    }

    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}