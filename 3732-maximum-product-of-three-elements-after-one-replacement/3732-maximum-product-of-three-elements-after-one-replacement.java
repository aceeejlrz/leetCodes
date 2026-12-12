class Solution {
    public long maxProduct(int[] nums) {
        long first = 0; // largest absolute value
        long second = 0; // second largest absolute value

        for (int num : nums) {
            long value = Math.abs(num);

            if (value > first) {
                second = first;
                first = value;
            } else if (value > second) {
                second = value;
            }
        }

        // Replace a third element with +/-100000, matching its sign to the pair's product
        return first * second * 100_000L;
    }
}