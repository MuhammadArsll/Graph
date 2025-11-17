package graph;

/**
 * Immutable weighted directed edge.
 *
 * Abstraction Function:
 *   AF(source, target, weight) = an edge representing source → target of weight.
 *
 * RI:
 *   1. source != null
 *   2. target != null
 *   3. weight > 0
 *
 * Safety from rep exposure:
 *   - All fields private & final
 *   - No setters
 */
public class Edge<L> {

    private final L source;
    private final L target;
    private final int weight;

    public Edge(L source, L target, int weight) {
        if (source == null || target == null)
            throw new IllegalArgumentException("Null vertex");

        if (weight <= 0)
            throw new IllegalArgumentException("Weight must be positive");

        this.source = source;
        this.target = target;
        this.weight = weight;

        checkRep();
    }

    private void checkRep() {
        assert source != null;
        assert target != null;
        assert weight > 0;
    }

    public L getSource() { return source; }
    public L getTarget() { return target; }
    public int getWeight() { return weight; }

    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}
