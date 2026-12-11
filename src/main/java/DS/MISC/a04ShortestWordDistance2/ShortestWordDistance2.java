package DS.MISC.a04ShortestWordDistance2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShortestWordDistance2 {
    // word → every index where it appears, in increasing order
    private final Map<String, List<Integer>> positions = new HashMap<>();

    public ShortestWordDistance2(String[] wordsDict) {
        for (int i = 0; i < wordsDict.length; i++) {
            positions.computeIfAbsent(wordsDict[i], w -> new ArrayList<>()).add(i);
        }
    }

    public int shortest(String word1, String word2) {
        List<Integer> a = positions.get(word1);
        List<Integer> b = positions.get(word2);

        int i = 0, j = 0, best = Integer.MAX_VALUE;
        while (i < a.size() && j < b.size()) {
            int x = a.get(i), y = b.get(j);
            best = Math.min(best, Math.abs(x - y));

            if (x < y) i++;      // a is behind, so move it forward
            else j++;            // b is behind, so move it forward
        }
        return best;
    }
}
