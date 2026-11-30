# [Count Paths Between Two Vertices](https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)
## Medium
Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[i] contains all vertices reachable from vertex i through a directed edge. You are also given two vertices u and v, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.Note: Since the number of distinct paths can be very large, return modulo 109 + 7.Examples:Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4Output: 4
Explanation: 
There are 4 paths from 0 to 4.
0 -&gt; 4
0 -&gt; 1 -&gt; 4
0 -&gt; 2 -&gt; 4
0 -&gt; 1 -&gt; 3 -&gt; 2 -&gt; 4.
Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3Output: 3
Explanation:
There are 3 paths from 0 to 3.
0 -&gt; 3
0 -&gt; 1 -&gt; 3
0 -&gt; 1 -&gt; 2 -&gt; 3.
