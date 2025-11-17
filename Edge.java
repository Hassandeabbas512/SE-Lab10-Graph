package graph;

public class Edge<L> {

    private final L source;
    private final L target;
    private final int weight;

    /**
     * Create a new edge.
     * @throws IllegalArgumentException if source/target is null or weight < 0
     */
    public Edge(L source, L target, int weight) {
        if (source == null || target == null || weight < 0) {
            throw new IllegalArgumentException("Invalid edge");
        }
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

    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}
