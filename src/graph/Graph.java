package graph;

import java.util.Map;
import java.util.Set;

/**
 * A mutable weighted directed graph with labeled vertices.
 * Vertices have distinct labels of an immutable type {@code L}.
 *
 * DO NOT CHANGE the specification.
 */
public interface Graph<L> {

    /**
     * Create an empty graph.
     */
    public static <L> Graph<L> empty() {
        // Default implementation is ConcreteEdgesGraph
        return new ConcreteEdgesGraph<>();
    }

    /**
     * Add a vertex to this graph.
     */
    public boolean add(L vertex);

    /**
     * Add, change, or remove a weighted directed edge in this graph.
     *
     * If weight > 0: add or update edge; vertices added if missing.
     * If weight == 0: remove edge if exists.
     *
     * Returns previous weight or 0 if none.
     */
    public int set(L source, L target, int weight);

    /**
     * Remove a vertex; any incident edges removed too.
     */
    public boolean remove(L vertex);

    /**
     * Get all the vertices in this graph.
     */
    public Set<L> vertices();

    /**
     * Get source vertices that point to target with weights.
     */
    public Map<L, Integer> sources(L target);

    /**
     * Get target vertices that source points to with weights.
     */
    public Map<L, Integer> targets(L source);
}
