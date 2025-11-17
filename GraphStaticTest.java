package graph;

import static org.junit.Assert.*;
import org.junit.Test;

public class GraphStaticTest {

    @Test
    public void testEmpty() {
        assertNotNull(Graph.empty());
    }
}
