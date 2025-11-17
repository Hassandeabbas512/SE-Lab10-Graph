package graph;

public class MySecondGraphTest extends GraphInstanceTest {
    @Override
    public <L> Graph<L> emptyInstance() {
        return new MySecondGraph<>();
    }
}
