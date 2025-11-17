package graph;

import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;

public abstract class GraphInstanceTest {

    public abstract <L> Graph<L> emptyInstance();

    @Test
    public void testInitialVerticesEmpty() {
        Graph<String> g = emptyInstance();
        assertTrue(g.vertices().isEmpty());
    }
    @Test
    public void testAddVertex() {
        Graph<String> g = emptyInstance();
        assertTrue(g.add("A"));
        assertFalse(g.add("A")); // duplicate
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        assertTrue(g.remove("A"));
        assertFalse(g.remove("A")); // removing again
    }

    @Test
    public void testSetAddEdge() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertEquals(0, g.set("A", "B", 5)); // new edge
        assertEquals(5, g.targets("A").get("B").intValue());
    }

    @Test
    public void testSetUpdateEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 10)); // previous weight returned
        assertEquals(10, g.targets("A").get("B").intValue());
    }

    @Test
    public void testSetRemoveEdge() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        assertEquals(5, g.set("A", "B", 0)); // removed
        assertFalse(g.targets("A").containsKey("B"));
    }

    @Test
    public void testVertices() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertTrue(g.vertices().contains("A"));
        assertTrue(g.vertices().contains("B"));
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testVerticesUnmodifiable() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.vertices().add("B"); // MUST throw
    }

    @Test
    public void testSources() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        g.set("C", "B", 3);

        Map<String, Integer> s = g.sources("B");

        assertEquals(2, s.size());
        assertEquals(5, (int) s.get("A"));
        assertEquals(3, (int) s.get("C"));
    }

    @Test
    public void testTargets() {
        Graph<String> g = emptyInstance();
        g.set("A", "B", 5);
        g.set("A", "C", 3);

        Map<String, Integer> t = g.targets("A");

        assertEquals(2, t.size());
        assertEquals(5, (int) t.get("B"));
        assertEquals(3, (int) t.get("C"));
    }


    // You will add tests for add(), remove(), set(), etc.
}

