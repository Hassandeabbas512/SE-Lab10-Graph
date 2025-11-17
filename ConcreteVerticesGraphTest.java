package graph;

public class ConcreteVerticesGraphTest extends GraphInstanceTest {
    @Override
    public <L> Graph<L> emptyInstance() {
        return new ConcreteVerticesGraph<>();
    }
}

