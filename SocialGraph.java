import java.util.*;

public class SocialGraph {
    private Map<String, List<String>> adjacencyList;

    public SocialGraph() {
        adjacencyList = new HashMap<>();
    }

    // Add a user to the graph
    public void addUser(String user) {
        adjacencyList.putIfAbsent(user, new ArrayList<>());
    }

    // Add a connection between two users
    public void addConnection(String user1, String user2) {
        adjacencyList.putIfAbsent(user1, new ArrayList<>());
        adjacencyList.putIfAbsent(user2, new ArrayList<>());
        adjacencyList.get(user1).add(user2);
        adjacencyList.get(user2).add(user1);
    }

    // Perform BFS starting from a given user
    public void bfs(String start) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String user = queue.poll();
            System.out.println(user);

            for (String neighbor : adjacencyList.get(user)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        SocialGraph graph = new SocialGraph();
        graph.addUser("Alice");
        graph.addUser("Bob");
        graph.addUser("Charlie");
        graph.addConnection("Alice", "Bob");
        graph.addConnection("Bob", "Charlie");
        graph.bfs("Alice");
    }
}