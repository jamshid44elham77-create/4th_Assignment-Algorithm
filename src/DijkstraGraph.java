import java.util.*;

public class DijkstraGraph {

    static class Edge {
        String target;
        int weight;

        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    private Map<String, List<Edge>> graph = new HashMap<>();

    public DijkstraGraph() {
        addEdge("Glasgow", "Stirling", 50);
        addEdge("Glasgow", "Edinburgh", 70);
        addEdge("Stirling", "Perth", 40);
        addEdge("Stirling", "Edinburgh", 50);
        addEdge("Perth", "Dundee", 60);
        addEdge("Perth", "Edinburgh", 100);
    }

    void addEdge(String from, String to, int weight) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(new Edge(to, weight));
        graph.get(to).add(new Edge(from, weight));
    }

    public void dijkstra(String start) {
        Map<String, Integer> dist = new HashMap<>();

        for (String node : graph.keySet()) {
            dist.put(node, Integer.MAX_VALUE);
        }

        dist.put(start, 0);

        PriorityQueue<String> pq =
                new PriorityQueue<>(Comparator.comparingInt(dist::get));

        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Edge edge : graph.get(current)) {
                int newDist = dist.get(current) + edge.weight;

                if (newDist < dist.get(edge.target)) {
                    dist.put(edge.target, newDist);
                    pq.add(edge.target);
                }
            }
        }

        System.out.println("Shortest distance from Edinburgh to Dundee: "
                + dist.get("Dundee"));
    }

    public static void main(String[] args) {
        DijkstraGraph g = new DijkstraGraph();
        g.dijkstra("Edinburgh");
    }
}