from collections import deque, defaultdict

def build_graph(edges, nodes):

    graph = defaultdict(list)
    in_degree = {node: 0 for node in nodes}

    for u, v in edges:
        graph[u].append(v)
        in_degree[v] += 1

    return graph, in_degree


def topological_sort(graph, in_degree):

    queue = deque()

    for node in in_degree:
        if in_degree[node] == 0:
            queue.append(node)

    topo_order = []

    while queue:
        node = queue.popleft()
        topo_order.append(node)

        for neighbor in graph[node]:
            in_degree[neighbor] -= 1

            if in_degree[neighbor] == 0:
                queue.append(neighbor)

    if len(topo_order) != len(in_degree):
        print("Invalid schedule: cycle detected")
    else:
        print("Valid study order:")
        print(" -> ".join(topo_order))


nodes = ["MA1","MA2","CS1","CS2","DS1","ALG"]

edges = [
    ("MA1","MA2"),
    ("MA1","CS1"),
    ("CS1","CS2"),
    ("MA2","DS1"),
    ("DS1","ALG")
]

graph, in_degree = build_graph(edges, nodes)

topological_sort(graph, in_degree)