package DS.MISC.a02NestedListWeightSum2;

import java.util.List;

public interface NestedInteger {
    boolean isInteger();              // is there a number in this box?
    Integer getInteger();             // get the number
    List<NestedInteger> getList();    // get the list of boxes inside
}
