package graph;

import java.util.*;

/**
 * Abstraction Function (AF):
 *   AF(this) = a directed weighted graph represented by graph map.
 *   graph.get(v) = all outgoing edges from v with weights.
 *
 * Representation Invariant (RI):
 *   - graph is not null
 *   - all vertices are not null
 *   - all adjacency maps are not null
 *   - all weights are >= 0
 *
 * Safety from Rep Exposure:
 *   - graph is private
 *   - vertices() returns unmodifiable set
 *   - targets() returns unmodifiable map
 *   - sources() returns a new map (defensive copy)
 */


public class MySecondGraph<L> implements Graph<L> {

    private final Map<L, Map<L, Integer>> graph = new HashMap<>();

    private void checkRep() {
        for (L v : graph.keySet()) {
            assert v != null;
            assert graph.get(v) != null;
        }
    }

    @Override
    public boolean add(L vertex) {
        if (graph.containsKey(vertex)) return false;
        graph.put(vertex, new HashMap<>());
        checkRep();
        return true;
    }

    @Override
    public int set(L source, L target, int weight) {
        add(source);
        add(target);

        Map<L, Integer> edges = graph.get(source);

        if (weight == 0) {
            Integer old = edges.remove(target);
            return old == null ? 0 : old;
        }

        Integer old = edges.put(target, weight);
        checkRep();
        return old == null ? 0 : old;
    }

    @Override
    public boolean remove(L vertex) {
        if (!graph.containsKey(vertex)) return false;

        graph.remove(vertex);

        for (L v : graph.keySet()) {
            graph.get(v).remove(vertex);
        }
        return true;
    }

    @Override
    public Set<L> vertices() {
        return Collections.unmodifiableSet(graph.keySet());
    }

    @Override
    public Map<L, Integer> sources(L target) {
        Map<L, Integer> result = new HashMap<>();
        for (L src : graph.keySet()) {
            if (graph.get(src).containsKey(target)) {
                result.put(src, graph.get(src).get(target));
            }
        }
        return result;
    }

    @Override
    public Map<L, Integer> targets(L source) {
        return Collections.unmodifiableMap(graph.getOrDefault(source, new HashMap<>()));
    }

    @Override
    public String toString() {
        return graph.toString();
    }
}
