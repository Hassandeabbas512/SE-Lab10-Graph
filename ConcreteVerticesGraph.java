package graph;

import java.util.*;

/**
 * Abstraction Function (AF):
 *   AF(this) = a directed weighted graph where:
 *      - each key in edges is a vertex
 *      - edges.get(v) is a map of (target -> weight)
 *      - there is an edge v -> u with weight w iff edges.get(v).get(u) = w
 *
 * Representation Invariant (RI):
 *   - No vertex is null
 *   - For every vertex v, edges.get(v) is not null
 *   - No target vertex is null
 *   - All weights are >= 0
 *
 * Safety from Rep Exposure:
 *   - edges is private and never returned directly
 *   - vertices() returns an unmodifiable set
 *   - targets() returns an unmodifiable map
 *   - sources() returns a defensive copy
 */


public class ConcreteVerticesGraph<L> implements Graph<L> {

    private final Map<L, Map<L, Integer>> edges = new HashMap<>();

    public ConcreteVerticesGraph() {
        checkRep();
    }

    private void checkRep() {
        for (L v : edges.keySet()) {
            assert v != null;
            assert edges.get(v) != null;
            for (L target : edges.get(v).keySet()) {
                assert target != null;
                assert edges.get(v).get(target) >= 0;
            }
        }
    }

    @Override
    public boolean add(L vertex) {
        if (edges.containsKey(vertex)) return false;
        edges.put(vertex, new HashMap<>());
        checkRep();
        return true;
    }

    @Override
    public int set(L source, L target, int weight) {
        add(source);
        add(target);

        if (weight == 0) {
            Map<L, Integer> map = edges.get(source);
            Integer prev = map.remove(target);
            return prev == null ? 0 : prev;
        }

        Map<L, Integer> map = edges.get(source);
        Integer prev = map.put(target, weight);
        checkRep();
        return prev == null ? 0 : prev;
    }

    @Override
    public boolean remove(L vertex) {
        if (!edges.containsKey(vertex)) return false;

        edges.remove(vertex);

        for (L v : edges.keySet()) {
            edges.get(v).remove(vertex);
        }

        checkRep();
        return true;
    }

    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(edges.keySet());
    }

    @Override
    public Map<L, Integer> sources(L target) {
        Map<L, Integer> result = new HashMap<>();
        for (L src : edges.keySet()) {
            if (edges.get(src).containsKey(target)) {
                result.put(src, edges.get(src).get(target));
            }
        }
        return result;
    }

    @Override
    public Map<L, Integer> targets(L source) {
        return Collections.unmodifiableMap(edges.getOrDefault(source, new HashMap<>()));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Graph:\n");
        for (L src : edges.keySet()) {
            for (L tgt : edges.get(src).keySet()) {
                sb.append(src + " -> " + tgt + " (" + edges.get(src).get(tgt) + ")\n");
            }
        }
        return sb.toString();
    }
}
