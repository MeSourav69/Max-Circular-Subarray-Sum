class Solution {
    public int maxCircularSum(int arr[]) {
        int totalSum = 0;
        
        int maxKadane = arr[0], curMax = 0;
        int minKadane = arr[0], curMin = 0;

        for (int x : arr) {
            curMax = Math.max(x, curMax + x);
            maxKadane = Math.max(maxKadane, curMax);

            curMin = Math.min(x, curMin + x);
            minKadane = Math.min(minKadane, curMin);

            totalSum += x;
        }

        if (maxKadane < 0)
            return maxKadane;

        return Math.max(maxKadane, totalSum - minKadane);
    }
}

