package DS.MISC.a03FindTheCelebrity;

public class FindCelebrity {
    public int findCelebrity(int n) {
        // Step 1: narrow it down to one candidate
        int candidate = 0;
        for (int i = 1; i < n; i++) {
            if (knows(candidate, i)) {
                candidate = i;          // the old candidate knows someone, so they're out
            }
        }

        // Step 2: check that candidate
        for (int i = 0; i < n; i++) {
            if (i == candidate) continue;

            if (knows(candidate, i) || !knows(i, candidate)) {
                return -1;
            }
        }

        return candidate;
    }

    private boolean knows(int candidate, int i) {
        return false;
    }
}