package DS.MISC.a02NestedListWeightSum2;

import java.util.List;

/**
 * Just say for every element its [weight = maxDepth - depth + 1] => (maxDepth + 1) * sum - weighted
 */
class NestedListWeightSum2 {
    private int sum, weighted, maxDepth;

    public int depthSumInverse(List<NestedInteger> nestedList) {
        sum = weighted = maxDepth = 0;
        dfs(nestedList, 1);
        return (maxDepth + 1) * sum - weighted;
    }

    private void dfs(List<NestedInteger> list, int depth) {
        for (NestedInteger item : list) {
            if (item.isInteger()) {
                sum += item.getInteger();
                weighted += item.getInteger() * depth;
                maxDepth = Math.max(maxDepth, depth);
            } else {
                dfs(item.getList(), depth + 1);
            }
        }
    }
}

