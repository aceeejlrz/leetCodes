class Solution {
    public long maxAlternatingSum(int[] nums) {
        long unreachable = Long.MIN_VALUE / 4;

        // plus / minus: sign given to the last chosen element
        long plus = unreachable, minus = unreachable;               // no deletion yet
        long deletedPlus = unreachable, deletedMinus = unreachable; // one deletion used
        long best = unreachable;

        for (int x : nums) {
            long nextPlus = Math.max(x, minus + x); // start here or extend
            long nextMinus = plus - x;

            long nextDeletedPlus = Math.max(deletedMinus + x, plus);   // extend, or delete x
            long nextDeletedMinus = Math.max(deletedPlus - x, minus); // extend, or delete x

            plus = nextPlus;
            minus = nextMinus;
            deletedPlus = nextDeletedPlus;
            deletedMinus = nextDeletedMinus;

            best = Math.max(best, Math.max(plus, minus));
            best = Math.max(best, Math.max(deletedPlus, deletedMinus));
        }

        return best;
    }
}