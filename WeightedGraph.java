import java.util.*;

public class WeightedGraph<V> {
    private final boolean undirected;
    private final Map<V, Vertex<V>> verticesMap = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(V v) {
        if (!verticesMap.containsKey(v)) {
            verticesMap.put(v, new Vertex<>(v));
        }
    }

    public void addEdge(V source, V dest, double weight) {
        addVertex(source);
        addVertex(dest);

        if (source.equals(dest)) return;

        Vertex<V> sourceVertex = verticesMap.get(source);
        Vertex<V> destVertex = verticesMap.get(dest);

        sourceVertex.addAdjacentVertex(destVertex, weight);
        if (undirected) {
            destVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }

    public Vertex<V> getVertex(V v) {
        return verticesMap.get(v);
    }

    public boolean hasVertex(V v) {
        return verticesMap.containsKey(v);
    }

    public List<V> adjacencyList(V v) {
        if (!hasVertex(v)) return null;

        List<V> neighbors = new LinkedList<>();
        for (Vertex<V> neighbor : verticesMap.get(v).getAdjacentVertices().keySet()) {
            neighbors.add(neighbor.getData());
        }
        return neighbors;
    }
}