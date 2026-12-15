package Workspace;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Problem1Test {

    Problem1 problem1;

    Problem1Test() {
        problem1 = new Problem1();
    }

    @Test
    public void testSum() {
        assertEquals(2, problem1.sum(1, 1));
    }
}
