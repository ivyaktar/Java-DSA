The reason your original code didn't work comes down to how you were calculating the "cost" of moving to the next node.

In a standard Dijkstra's algorithm, you add weights (d[u]+w). In a Minimax problem, you are looking for the "widest path" or "minimum bottleneck," so you take the maximum of the current path and the new edge.

1. The Logical Flaw

Your original condition was: if (d[v] > d[u] && d[v] > w)

This condition is problematic for two reasons:

It misses the relationship: It checks if the current best distance to v is worse than d[u] AND worse than w separately. It doesn't account for the fact that to get to v via u, your bottleneck becomes the larger of the two: Math.max(d[u], w).

Incomplete updates: Even if d[v] was greater than w, it might not have been greater than d[u]. Your logic would skip updates that were actually improvements.

2. How the Fix Works

The minimax logic works like this: To reach node v through node u, the maximum edge weight you encounter on that specific path is either:

The maximum weight already encountered to get to u (d[u]).

The weight of the edge you just crossed to get from u to v (w).

By using newDist = Math.max(d[u], w), you are saying: "The cost to reach v via this route is the size of the biggest 'hurdle' on the path."

Comparison Table

Feature	Standard Dijkstra (Shortest Path)	Minimax Dijkstra (Minimum Bottleneck)
Goal	Minimize the sum of edges	Minimize the maximum single edge
Relaxation	d[v] = d[u] + w	d[v] = Math.max(d[u], w)
Logic	Total fuel spent.	The height of the tallest bridge your truck must fit under.