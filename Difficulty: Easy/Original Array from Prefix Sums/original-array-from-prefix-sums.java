class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        if (presum == null || presum.length == 0) {
            return new ArrayList<>();
        }

        ArrayList<Integer> original = new ArrayList<>(presum.length);
        original.add(presum[0]);

        for (int i = 1; i < presum.length; i++) {
            original.add(presum[i] - presum[i - 1]);
        }

        return original;
    }
}