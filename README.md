A. Project Overview
This project implements a Graph data structure using an Adjacency List.
Graph: A structure made of nodes and the connections between them.
Vertices: The nodes of the graph (represented by the Vertex class) which hold a unique ID.
Edges: The connections between a source vertex and a destination vertex (represented by the Edge class).
BFS & DFS: Two main algorithms used to visit all vertices in a graph.
B. Class Descriptions
The project uses the following classes:

1. Vertex: Represents a single node. It has a private id and a getter method.
2. Edge: Represents a connection between two Vertex objects.
3. Graph: The main class that manages the structure using an Adjacency List. This is more memory-efficient than a matrix for most graphs.
4. Experiment & Main: These classes create graphs of different sizes (10, 30, and 100 vertices), run the traversals, and measure time using System.nanoTime().


 C. Algorithm Descriptions
1. Breadth-First Search (BFS) 
How it works: It starts at a root node, adds it to a queue, and marks it as visited. It then visits all neighbors of that node before moving to the next level.
Use Cases: Finding the shortest path in unweighted graphs, GPS navigation, and social network "friend suggestions".
Time Complexity: $O(V+E)$, where V is vertices and E is edges.

2. Depth-First Search (DFS) 
How it works: It starts at a root node and moves as deep as possible along each branch using Recursion (or a Stack) before backtracking.
Use Cases: Solving puzzles (like mazes), topological sorting, and finding cycles in a graph.
Time Complexity: $O(V+E)$.

D. Experimental Results & Analysis
Performance Comparison Table 

| Graph Size | BFS Time (ns) | DFS Time (ns) |

| 10 vertices | 3,893,800 | 527,200 |

| 30 vertices | 131,200 | 93,600 |

| 100 vertices | 384,000 | 239,400 |


Analysis (Questions & Answers) 

1. How does size affect performance? As the number of vertices increases from 30 to 100, the execution time grows. However, the very first test (10 vertices) often shows a higher time (3,893,800 ns) due to "JVM Warmup" - the time Java spends loading classes and optimizing the code during its first run. After the initial start, the time scales more predictably with the graph size.

2. Which traversal is faster? In these experiments, DFS was faster than BFS in all cases. This is likely because DFS uses simple recursion (stack), while BFS requires creating and managing a Queue object and its nodes, which adds overhead.

3. Do results match $O(V+E)$ complexity? Yes, once the JVM is warmed up (comparing 30 to 100 vertices), we see that the time increases as the number of vertices ($V$) and edges ($E$) grows.

4. How does structure affect the order
Since we used a circular structure, BFS explored the graph in "waves" (visiting neighbors 1 and 9 first, then 2 and 8). DFS followed a straight path through the connections (0 to 1 to 2...) until it visited the entire circle.


5. When is BFS better than DFS? BFS is preferred when you need to find the shortest path between two nodes in an unweighted graph.


6. What are DFS limitations? DFS can lead to a StackOverflowError if the graph is extremely deep because of recursive calls. It also does not guarantee finding the shortest path to a node.



E. Screenshots 

1. 
Graph structure output: <img width="397" height="343" alt="image" src="https://github.com/user-attachments/assets/d7602f9b-5444-4d80-854f-b21963d40ddc" />



2. 
BFS and DFS traversal output: <img width="332" height="71" alt="image" src="https://github.com/user-attachments/assets/b15dcfad-0737-4f84-b810-1ff51c1e4fd8" />
 


3. Performance results (10, 30, 100): <img width="562" height="360" alt="image" src="https://github.com/user-attachments/assets/aa4b18dd-88c6-42a3-b215-15adf9aeb0d7" />


F. Reflection Section 

Through this assignment, I learned how to implement and manage graph data structures. Using an Adjacency List showed me how to store connections efficiently without wasting memory. I also saw the practical difference between BFS (which uses a Queue/FIFO) and DFS (which uses Recursion/LIFO).

The biggest challenge was correctly tracking visited nodes using a Set<Integer> to prevent infinite loops, especially in undirected connections. Measuring performance with System.nanoTime() successfully confirmed the theoretical $O(V+E)$ complexity for different graph sizes.
