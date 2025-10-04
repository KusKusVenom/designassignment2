package algorithms;

import algorithms.Majority.Metrics;
import algorithms.Majority.Result;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MajorityTest {

    @Test
    public void testEmpty() {
        Result r = Majority.findMajority(new int[]{}, new Metrics());
        assertFalse(r.isMajority);
        assertNull(r.candidate);
    }

    @Test
    public void testSingleElement() {
        Result r = Majority.findMajority(new int[]{5}, new Metrics());
        assertTrue(r.isMajority);
        assertEquals(5, r.candidate);
    }

    @Test
    public void testNoMajority() {
        Result r = Majority.findMajority(new int[]{1, 2, 3, 4}, new Metrics());
        assertFalse(r.isMajority);
    }

    @Test
    public void testWithMajority() {
        Result r = Majority.findMajority(new int[]{2, 2, 1, 2, 3, 2, 2}, new Metrics());
        assertTrue(r.isMajority);
        assertEquals(2, r.candidate);
    }
}
