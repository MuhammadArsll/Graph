package graph;

import java.util.*;

/**
 * Weighted directed graph represented using:
 *  - Set<L> vertices
 *  - List<Edge<L>> edges
 *
 * Abstraction Function:
 *   AF(vertices, edges) = a directed weighted graph where:
 *     - vertices contains all vertex labels in the graph
 *     - edges stores every directed edge with weight > 0
 *
 * Representation Invariant:
 *   1. vertices != null
 *   2. edges != null
 *   3. Every edge's source and target exist inside vertices
 *   4. All edges have positive weight
 *   5. No duplicate edges (unique source-target pairs)
 *
 * Safety From Rep Exposure:
 *   - vertices() returns unmodifiable defensive copy
 *   - sources() and targets() return new maps
 *   - Edges inside list are immutable
 */
public class ConcreteEdgesGraph<L> implements Graph<L> {

    private final Set<L> vertices = new HashSet<>();
    private final List<Edge<L>> edges = new ArrayList<>();

    public ConcreteEdgesGraph() {
        checkRep();
    }

    private void checkRep() {
        assert vertices != null;
        assert edges != null;

        for (Edge<L> e : edges) {
            assert vertices.contains(e.getSource());
            assert vertices.contains(e.getTarget());
            assert e.getWeight() > 0;
        }
    }

    @Override
    public boolean add(L vertex) {
        Objects.requireNonNull(vertex, "Vertex cannot be null");
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(L source, L target, int weight) {
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);

        // ensure vertices exist
        vertices.add(source);
        vertices.add(target);

        // find existing edge
        Edge<L> existing = null;
        for (Edge<L> e : edges) {
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                existing = e;
                break;
            }
        }

        int oldWeight = (existing == null ? 0 : existing.getWeight());

        // remove if weight=0
        if (weight == 0) {
            edges.remove(existing);
            checkRep();
            return oldWeight;
        }

        // update existing
        if (existing != null) {
            edges.remove(existing);
        }

        edges.add(new Edge<>(source, target, weight));
        checkRep();
        return oldWeight;
    }

    @Override
    public boolean remove(L vertex) {
        boolean existed = vertices.remove(vertex);

        if (!existed) return false;

        // remove related edges
        edges.removeIf(e ->
                e.getSource().equals(vertex) ||
                e.getTarget().equals(vertex));

        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<L, Integer> sources(L target) {
        Map<L, Integer> map = new HashMap<>();
        for (Edge<L> e : edges) {
            if (e.getTarget().equals(target)) {
                map.put(e.getSource(), e.getWeight());
            }
        }
        return map;
    }

    @Override
    public Map<L, Integer> targets(L source) {
        Map<L, Integer> map = new HashMap<>();
        for (Edge<L> e : edges) {
            if (e.getSource().equals(source)) {
                map.put(e.getTarget(), e.getWeight());
            }
        }
        return map;
    }

    @Override
    public String toString() {
        return "Vertices: " + vertices + "\nEdges: " + edges;
    }
}
