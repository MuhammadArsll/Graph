package graph;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Map;
import java.util.Set;

/**
 * Abstract tests for Graph implementations. Implementations must override
 * emptyInstance() to provide a fresh empty graph for every test.
 */
public abstract class GraphInstanceTest {

    /** Return a new empty graph of the implementation under test. */
    public abstract Graph<String> emptyInstance();

    /*
     * Testing strategy (brief):
     * - vertices(): initially empty, after add, after remove
     * - add(): add new true, duplicate false, null -> IllegalArgumentException
     * - remove(): existing true, non-existent false
     * - set(): add edge (returns 0), update edge (returns previous), delete edge (return prev)
     * - set(): negative weight -> IllegalArgumentException, null source/target -> IllegalArgumentException
     * - sources/targets: correctness before/after add/update/delete
     */

    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("Expected new graph to have no vertices",
                Set.of(), emptyInstance().vertices());
    }

    @Test
    public void testAddVertex() {
        Graph<String> g = emptyInstance();
        assertTrue("Adding new vertex should return true", g.add("A"));
        assertTrue(g.vertices().contains("A"));
    }

    @Test
    public void testAddDuplicateVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertFalse("Adding duplicate vertex should return false", g.add("A"));
        assertEquals(1, g.vertices().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddNullVertexThrows() {
        emptyInstance().add(null);
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue("Removing existing vertex should return true", g.remove("A"));
        assertFalse(g.vertices().contains("A"));
    }

    @Test
    public void testRemoveNonExistentVertex() {
        Graph<String> g = emptyInstance();
        assertFalse(g.remove("X"));
    }

    @Test
    public void testAddEdge() {
        Graph<String> g = emptyInstance();
        int prev = g.set("A", "B", 5);
        assertEquals(0, prev);
        assertEquals(5, (int) g.targets("A").get("B"));
        assertTrue(g.vertices().contains("A"));
        assertTrue(g.vertices().contains("B"));
    }

    @Test
    public void testUpdateEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        int prev = g.set("A", "B", 10);
        assertEquals(5, prev);
        assertEquals(10, (int) g.targets("A").get("B"));
    }

    @Test
    public void testDeleteEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        int prev = g.set("A", "B", 0);
        assertEquals(5, prev);
        assertFalse(g.targets("A").containsKey("B"));
        assertFalse(g.sources("B").containsKey("A"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetNegativeWeightThrows() {
        emptyInstance().set("A", "B", -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetNullSourceThrows() {
        emptyInstance().set(null, "B", 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSetNullTargetThrows() {
        emptyInstance().set("A", null, 1);
    }

    @Test
    public void testSourcesAndTargets() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 4);
        g.set("C", "B", 7);
        Map<String, Integer> sourcesB = g.sources("B");
        assertEquals(2, sourcesB.size());
        assertEquals(4, (int) sourcesB.get("A"));
        assertEquals(7, (int) sourcesB.get("C"));

        Map<String, Integer> targetsA = g.targets("A");
        assertEquals(1, targetsA.size());
        assertEquals(4, (int) targetsA.get("B"));
    }

    @Test
    public void testSourcesTargetsAfterRemoveVertex() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        g.set("C", "A", 3);

        assertTrue(g.vertices().contains("A"));
        assertTrue(g.remove("A"));

        // A removed, edges touching A removed
        assertFalse(g.vertices().contains("A"));
        assertFalse(g.targets("C").containsKey("A"));
        assertFalse(g.sources("B").containsKey("A"));
    }
}
