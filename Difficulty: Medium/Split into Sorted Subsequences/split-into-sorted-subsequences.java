import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        List<Integer> tails = new ArrayList<>();

        for (int num : arr) {
            int idx = upperBound(tails, num);
            if (idx == tails.size()) {
                tails.add(num);
            } else {
                tails.set(idx, num);
            }
        }

        return tails.size();
    }

    private int upperBound(List<Integer> list, int target) {
        int left = 0, right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}