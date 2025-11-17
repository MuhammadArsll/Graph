package graph;

import java.util.*;

/**
 * Graph implementation using Set<L> vertices and List<Edge<L>> edges.
 *
 * Representation:
 * - vertices: set of labels
 * - edges: list of Edge objects, each with positive weight
 */
public class ConcreteEdgesGraph<L> implements Graph<L> {

    private final Set<L> vertices = new HashSet<>();
    private final List<Edge<L>> edges = new ArrayList<>();

    // Rep invariant: each edge's source/target are in vertices and weight > 0
    private void checkRep() {
        for (Edge<L> e : edges) {
            assert e != null;
            assert e.getWeight() > 0;
            assert vertices.contains(e.getSource());
            assert vertices.contains(e.getTarget());
        }
    }

    public ConcreteEdgesGraph() {
        // empty
        checkRep();
    }

    @Override
    public boolean add(L vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("vertex cannot be null");
        }
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(L source, L target, int weight) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("source/target cannot be null");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("weight cannot be negative");
        }

        // Ensure vertices exist for add/update cases
        if (weight > 0) {
            vertices.add(source);
            vertices.add(target);
        }

        // Look for existing edge
        Iterator<Edge<L>> it = edges.iterator();
        while (it.hasNext()) {
            Edge<L> e = it.next();
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                int prev = e.getWeight();
                if (weight == 0) {
                    // remove edge
                    it.remove();
                } else {
                    // update weight
                    e.setWeight(weight);
                }
                checkRep();
                return prev;
            }
        }

        // No existing edge
        if (weight > 0) {
            edges.add(new Edge<>(source, target, weight));
        }

        checkRep();
        return 0;
    }

    @Override
    public boolean remove(L vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("vertex cannot be null");
        }
        if (!vertices.contains(vertex)) return false;

        // remove vertex
        vertices.remove(vertex);
        // remove incident edges
        edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));

        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        // defensive copy
        return new HashSet<>(vertices);
    }

    @Override
    public Map<L, Integer> sources(L target) {
        if (target == null) {
            throw new IllegalArgumentException("target cannot be null");
        }
        Map<L, Integer> result = new HashMap<>();
        for (Edge<L> e : edges) {
            if (e.getTarget().equals(target)) {
                result.put(e.getSource(), e.getWeight());
            }
        }
        return Collections.unmodifiableMap(result);
    }

    @Override
    public Map<L, Integer> targets(L source) {
        if (source == null) {
            throw new IllegalArgumentException("source cannot be null");
        }
        Map<L, Integer> result = new HashMap<>();
        for (Edge<L> e : edges) {
            if (e.getSource().equals(source)) {
                result.put(e.getTarget(), e.getWeight());
            }
        }
        return Collections.unmodifiableMap(result);
    }

    @Override
    public String toString() {
        return "Vertices: " + vertices.toString() + " Edges: " + edges.toString();
    }
}

/**
 * Edge class used by ConcreteEdgesGraph.
 * Immutable source/target, mutable positive weight.
 */
class Edge<L> {
    private final L source;
    private final L target;
    private int weight; // strictly positive for existing edges

    public Edge(L source, L target, int weight) {
        if (source == null || target == null) throw new IllegalArgumentException("null endpoint");
        if (weight <= 0) throw new IllegalArgumentException("weight must be > 0");
        this.source = source;
        this.target = target;
        this.weight = weight;
    }

    public L getSource() {
        return source;
    }

    public L getTarget() {
        return target;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int w) {
        if (w <= 0) throw new IllegalArgumentException("weight must be > 0");
        this.weight = w;
    }

    @Override
    public String toString() {
        return source + "->" + target + "(" + weight + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Edge)) return false;
        Edge<?> other = (Edge<?>) o;
        return Objects.equals(source, other.source)
            && Objects.equals(target, other.target)
            && weight == other.weight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, target, weight);
    }
}
