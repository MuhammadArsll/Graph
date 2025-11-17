package graph;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.Set;

public class GraphStaticTest {

    @Test
    public void testEmptyGraphIsEmpty() {
        Graph<String> g = Graph.empty();
        assertTrue("New graph should have no vertices", g.vertices().isEmpty());
    }

    @Test
    public void testEmptyReturnsUniqueInstances() {
        Graph<String> g1 = Graph.empty();
        Graph<String> g2 = Graph.empty();
        assertNotSame("Graph.empty() must create a new instance", g1, g2);
    }

    @Test
    public void testEmptyInstanceWorks() {
        Graph<String> g = Graph.empty();
        assertTrue(g.add("x"));
        assertEquals(Set.of("x"), g.vertices());
    }
}
