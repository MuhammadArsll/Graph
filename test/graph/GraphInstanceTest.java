package graph;

import static org.junit.Assert.*;

import java.util.Map;
import java.util.Set;

import org.junit.Test;

public abstract class GraphInstanceTest {

    /**
     * Overridden by each implementation-specific test subclass
     * to construct a new empty graph.
     */
    protected abstract Graph<String> emptyInstance();

    @Test
    public void testInitialVerticesEmpty() {
        Graph<String> graph = emptyInstance();
        assertTrue("New graph should have no vertices", graph.vertices().isEmpty());
    }

    @Test
    public void testAddVertex() {
        Graph<String> graph = emptyInstance();

        assertTrue(graph.add("A"));
        assertFalse(graph.add("A")); // duplicate
        assertEquals(Set.of("A"), graph.vertices());
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> graph = emptyInstance();

        graph.add("A");
        graph.add("B");
        graph.set("A", "B", 5);

        assertTrue(graph.remove("A"));
        assertFalse(graph.remove("A")); // already removed

        assertEquals(Set.of("B"), graph.vertices());
        assertTrue(graph.sources("B").isEmpty());
    }

    @Test
    public void testAddEdge() {
        Graph<String> g = emptyInstance();

        assertEquals(0, g.set("A", "B", 3));  // new edge
        assertEquals(3, g.set("A", "B", 5));  // update weight
        assertEquals(5, g.targets("A").get("B").intValue());
    }

    @Test
    public void testRemoveEdgeWithZeroWeight() {
        Graph<String> g = emptyInstance();

        g.set("A", "B", 10);
        assertEquals(10, g.set("A", "B", 0)); // remove edge
        assertTrue(g.targets("A").isEmpty());
    }

    @Test
    public void testVerticesList() {
        Graph<String> g = emptyInstance();

        g.add("A");
        g.add("B");
        g.add("C");

        assertEquals(Set.of("A", "B", "C"), g.vertices());
    }

    @Test
    public void testSources() {
        Graph<String> g = emptyInstance();

        g.set("A", "X", 5);
        g.set("B", "X", 3);

        Map<String, Integer> sources = g.sources("X");

        assertEquals(2, sources.size());
        assertEquals(5, sources.get("A").intValue());
        assertEquals(3, sources.get("B").intValue());
    }

    @Test
    public void testTargets() {
        Graph<String> g = emptyInstance();

        g.set("A", "B", 7);
        g.set("A", "C", 4);

        Map<String, Integer> targets = g.targets("A");

        assertEquals(2, targets.size());
        assertEquals(7, targets.get("B").intValue());
        assertEquals(4, targets.get("C").intValue());
    }
}
