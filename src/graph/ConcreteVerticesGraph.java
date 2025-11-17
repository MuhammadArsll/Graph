package graph;

import java.util.*;

/**
 * Graph implementation using a list of Vertex objects.
 */
public class ConcreteVerticesGraph<L> implements Graph<L> {

    private final List<Vertex<L>> vertices = new ArrayList<>();

    private void checkRep() {
        Set<L> seen = new HashSet<>();
        for (Vertex<L> v : vertices) {
            assert v != null;
            assert v.getName() != null;
            assert !seen.contains(v.getName());
            seen.add(v.getName());
        }
    }

    public ConcreteVerticesGraph() {
        checkRep();
    }

    private Vertex<L> getVertex(L name) {
        for (Vertex<L> v : vertices) {
            if (v.getName().equals(name)) return v;
        }
        return null;
    }

    @Override
    public boolean add(L vertex) {
        if (vertex == null) throw new IllegalArgumentException("vertex null");
        if (getVertex(vertex) != null) return false;
        vertices.add(new Vertex<>(vertex));
        checkRep();
        return true;
    }

    @Override
    public int set(L source, L target, int weight) {
        if (source == null || target == null) throw new IllegalArgumentException("null");
        if (weight < 0) throw new IllegalArgumentException("negative weight");

        Vertex<L> s = getVertex(source);
        if (s == null) {
            add(source);
            s = getVertex(source);
        }
        Vertex<L> t = getVertex(target);
        if (t == null) {
            add(target);
            t = getVertex(target);
        }

        int prev = s.setTarget(target, weight);
        checkRep();
        return prev;
    }

    @Override
    public boolean remove(L vertex) {
        if (vertex == null) throw new IllegalArgumentException("vertex null");
        Vertex<L> v = getVertex(vertex);
        if (v == null) return false;

        vertices.remove(v);
        // remove incoming edges
        for (Vertex<L> other : vertices) {
            other.removeTarget(vertex);
        }
        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        Set<L> set = new HashSet<>();
        for (Vertex<L> v : vertices) set.add(v.getName());
        return set;
    }

    @Override
    public Map<L, Integer> sources(L target) {
        if (target == null) throw new IllegalArgumentException("target null");
        Map<L, Integer> map = new HashMap<>();
        for (Vertex<L> v : vertices) {
            Integer w = v.getTargets().get(target);
            if (w != null) map.put(v.getName(), w);
        }
        return Collections.unmodifiableMap(map);
    }

    @Override
    public Map<L, Integer> targets(L source) {
        if (source == null) throw new IllegalArgumentException("source null");
        Vertex<L> v = getVertex(source);
        if (v == null) return Collections.unmodifiableMap(new HashMap<>());
        return v.getTargets();
    }

    @Override
    public String toString() {
        return vertices.toString();
    }
}

/**
 * Vertex class for ConcreteVerticesGraph.
 */
class Vertex<L> {
    private final L name;
    private final Map<L, Integer> targets = new HashMap<>();

    public Vertex(L name) {
        if (name == null) throw new IllegalArgumentException("name null");
        this.name = name;
    }

    public L getName() {
        return name;
    }

    public Map<L, Integer> getTargets() {
        return Collections.unmodifiableMap(new HashMap<>(targets));
    }

    /**
     * Set target weight; if weight==0 remove edge.
     * Return previous weight or 0 if none.
     */
    public int setTarget(L target, int weight) {
        if (target == null) throw new IllegalArgumentException("target null");
        if (weight < 0) throw new IllegalArgumentException("negative weight");

        Integer prev = targets.get(target);
        if (weight == 0) {
            targets.remove(target);
            return prev == null ? 0 : prev;
        } else {
            targets.put(target, weight);
            return prev == null ? 0 : prev;
        }
    }

    public void removeTarget(L target) {
        targets.remove(target);
    }

    @Override
    public String toString() {
        return name + " -> " + targets.toString();
    }
}
