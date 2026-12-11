package DS.MISC.a07CapacityToShipPackagesWithinNDays;

public class CapacityToShipPackages {
    public int shipWithinDays(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w);    // must carry the heaviest package
            hi += w;                 // everything in one day always works
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (daysNeeded(weights, mid) <= days) {
                hi = mid;            // works: try smaller (mid might be the answer)
            } else {
                lo = mid + 1;        // too small: need a bigger ship
            }
        }
        return lo;
    }

    private int daysNeeded(int[] weights, int capacity) {
        int daysUsed = 1, load = 0;
        for (int w : weights) {
            if (load + w > capacity) {
                daysUsed++;
                load = 0;
            }
            load += w;
        }
        return daysUsed;
    }
}
