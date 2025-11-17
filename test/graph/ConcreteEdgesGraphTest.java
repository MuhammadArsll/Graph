package graph;

/**
 * Adapter to run GraphInstanceTest for ConcreteEdgesGraph.
 */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {

    @Override
    public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph<>();
    }
}
