import java.util.List;

class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map
    String[] vertices = {
      "Liberal Arts",               // 0
      "Student Services",           // 1
      "Health Careers & Sciences",  // 2
      "Health Technologies Center", // 3
      "Recreation Center",          // 4
      "Technology Learning Center", // 5
      "Business & Technology",      // 6
      "Theatre"                     // 7
    };
    // 2-Define Edges
    int[][] edges = {
      // Liberal Arts (0)
      {0, 1}, {0, 6}, {0, 7},
      // Student Services (1)
      {1, 0}, {1, 2}, {1, 5},
      // Health Careers & Sciences (2)
      {2, 1}, {2, 3}, {2, 4},
      // Health Technologies Center (3)
      {3, 2},
      // Recreation Center (4)
      {4, 2},
      // Technology Learning Center (5)
      {5, 1}, {5, 6},
      // Business & Technology (6)
      {6, 0}, {6, 5}, {6, 7},
      // Theatre (7)
      {7, 0}, {7, 6}
    };
    // 3. Create the graph (name "graph") using the vertices and edges
    Graph<String> graph = new UnweightedGraph<>(vertices, edges);
    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
    int startIndex = graph.getIndex("Business & Technology");
    UnweightedGraph<String>.SearchTree dfs = graph.dfs(startIndex);
    // 5. Retrieve and print the search order of the DFS traversal
    List<Integer> searchOrder = dfs.getSearchOrder();
    System.out.print("DFS Search Order: ");
    for (int i = 0; i < searchOrder.size(); i++) {
      System.out.print(graph.getVertex(searchOrder.get(i)));
      if (i < searchOrder.size() - 1) {
        System.out.print(" -> ");
      }
    }
    System.out.println();
    // 6. Print the parent-child relationships for each vertex during the DFS traversal
    System.out.println("Parent-Child Relationships:");
    for (int i = 0; i < graph.getSize(); i++) {
      int parentIndex = dfs.getParent(i);
      String parent = (parentIndex == -1) ? "None (root)" : graph.getVertex(parentIndex);
      System.out.println("  " + graph.getVertex(i) + " (vertex " + i + ") <- parent: " + parent);
    }
    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
    dfs.printPath(graph.getIndex("Health Technologies Center"));
    System.out.println();
    dfs.printPath(graph.getIndex("Student Services"));
    System.out.println();
    dfs.printPath(graph.getIndex("Recreation Center"));
    System.out.println();
     // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
     dfs.printTree();
    
  }
}