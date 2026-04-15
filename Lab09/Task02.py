def transitive_closure(n, graph):
    reach = [row[:] for row in graph]   

    for k in range(n):
        for i in range(n):
            for j in range(n):
                reach[i][j] = reach[i][j] or (reach[i][k] and reach[k][j])

    return reach


adj = [
    [0,1,0,0,0],   
    [0,0,1,0,0], 
    [0,0,0,0,0], 
    [0,1,0,0,1],  
    [0,1,1,0,0]    
]

n = 5

reach = transitive_closure(n, adj)

print("Reachability Matrix:")
for row in reach:
    print(row)

print("\nAnswers:")
print("Can server 0 reach server 2?", reach[0][2])
print("Can server 3 reach server 2?", reach[3][2])
print("Can server 2 reach server 0?", reach[2][0])