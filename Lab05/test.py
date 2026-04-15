def partition(Low,High,arr):
    pivot=arr[Low]
    i=Low+1
    for j in range(Low+1,High+1):
        if(arr[j]<pivot):
            arr[i],arr[j]=arr[j],arr[i]
            i+=1
    arr[Low],arr[i-1]=arr[i-1],arr[Low]
    return i-1


        
def QuickSort(L,M,arr):
    if(L<M):
        j=partition(L,M,arr)
        QuickSort(L,j-1,arr)
        QuickSort(j+1,M,arr)

n=int(input())
for _ in range(n):
    arr=list(map(int,input().split()))
    QuickSort(0,len(arr)-1,arr)
    print(*arr)
