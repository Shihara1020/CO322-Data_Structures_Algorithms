def combine(list1,list2):
    total_length=len(list1)+len(list2)
    Temp_list=[0]*total_length
    i=0
    j=0
    k=0

    while i<len(list1) and j<len(list2):
        if list1[i]<= list2[j]:
            Temp_list[k]=list1[i]
            i+=1
        else:
            Temp_list[k]=list2[j]
            j+=1
        k+=1

    while j<len(list2):
            Temp_list[k]=list2[j]
            j+=1
            k+=1
    while i<len(list1):
            Temp_list[k]=list1[i]
            i+=1
            k+=1

    return Temp_list
    


def mergeSort(listA):
    if len(listA)<=1:
         return listA
    
    mid = len(listA)//2
    left=mergeSort(listA[:mid])
    right=mergeSort(listA[mid:])
    return combine(left,right)



t=int(input())
for _ in range(t):
    list1=list(map(int,input().split()))
    sorted_list=mergeSort(list1)
    print(sorted_list)
