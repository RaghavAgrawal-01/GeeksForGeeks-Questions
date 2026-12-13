<h2><a href="https://www.geeksforgeeks.org/problems/santas-christmas-journey--151633/1">Count Node Visits for All Tree Paths</a></h2><h3>Difficulty Level : Difficulty: Hard</h3><hr><div class="problems_problem_content__Xm_eO" style="--text-color: var(--problem-text-color);"><p><span style="font-size: 14pt;">A tree has <strong>n</strong> nodes numbered 1 to n, connected by n - 1 edges given as<strong> edges[][]</strong>, where edges[i] = [u, v] indicates a direct edge between nodes u and v.</span></p><p><span style="font-size: 14pt;">You are also given <strong>queries[][]</strong>, where each query [u, v] represents the unique path from node u to node v. Every node on this path ( including u and v) is counted once. </span></p><p><span style="font-size: 14pt;">For each node, find how many times it was counted across all queries in queries[][].</span></p><p><span style="font-size: 14pt;"><strong>Note:</strong> The tree is connected and acyclic, with exactly n - 1 edges.</span></p><p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18.6667px;"><strong>Input: </strong>n = 5, edges[][] = [[1, 2], [1, 3], [3, 4], [3, 5]], queries[][] = [[1, 3], [2, 5], [1, 4]]<strong>
Output:</strong> [3, 1, 3, 1, 1]<strong>
Explanation:<br></strong></span><img style="max-width: 98%; margin: 1%; width: 246px; height: 229px;" draggable="false" src="https://media.geeksforgeeks.org/wp-content/uploads/20260930161016416273/2056958665.png" alt="2056958665"><span style="font-size: 18.6667px;">
- Query [1, 3]: the path visits nodes [1, 3].
- Query [2, 5]: the path visits nodes [2, 1, 3, 5].
- Query [1, 4]: the path visits nodes [1, 3, 4].
Node 1 is visited 3 times, node 2 is visited 1 time, node 3 is visited 3 times, and nodes 4 and 5 are each visited 1 time.</span></pre><pre><span style="font-size: 18.6667px;"><strong>Input: </strong>n = 4, edges[][] = [[1, 2], [2, 3], [2, 4]], queries[][] = [[1, 3], [4, 1]]<strong>
Output:</strong> [2, 2, 1, 1]<strong>
Explanation:
</strong>- Query [1, 3]: the path visits nodes [1, 2, 3].
- Query [4, 1]: the path visits nodes [4, 2, 1].
Node 1 is visited 2 times, node 2 is visited 2 times, nodes 3 and 4 are each visited 1 time.</span></pre><pre><span style="font-size: 18.6667px;"><strong>Input:</strong> n = 4, edges[][] = [[1, 2], [2, 3], [3, 4]], queries[][] = [[1, 3], [2, 3]]<strong>
Output:</strong> [1, 2, 2, 0]<strong>
Explanation:</strong>
- Query [1, 3]: the path visits nodes [1, 2, 3].
- Query [2, 3]: the path visits nodes [2, 3]. Node 1 is visited 1 time, node 2 is visited 2 times, node 3 is visited 2 times, and node 4 is not visited.</span></pre></div><br><p><span style=font-size:18px><strong>Topic Tags : </strong><br><code>Graph</code>&nbsp;<code>Tree</code>&nbsp;<code>Prefix Sum</code>&nbsp;<code>BFS</code>&nbsp;