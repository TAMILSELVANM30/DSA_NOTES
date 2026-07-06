TOPIC OF ARRAY:

->prifixsum

->sliding

->subset

->twopointer



"website:cps test"

------------------------------------------------------------------------------------------

in greeks for greaks:

topic:**first and last occurance**

code :

class GFG {

&nbsp;   ArrayList<Integer> find(int arr\[], int x) {

&nbsp;       int first0cc=-1;

&nbsp;       int i=0,j=arr.length-1;

&nbsp;       while(i<=j){

&nbsp;           int mid=(i+j)/2;

&nbsp;           if(arr\[mid]==x){

&nbsp;               if(mid==0 || arr\[mid-1]!=x){//last occurance

&nbsp;                   firrst0cc=mid;

&nbsp;                   break;

&nbsp;               }else{

&nbsp;                   j=mid-1; //at middle ,last occurance is at right 

&nbsp;               }

&nbsp;           }else if (arr\[mid]<x){

&nbsp;                i=mid+1;

&nbsp;           

&nbsp;           }else{

&nbsp;               

&nbsp;               j=mid-1;

&nbsp;           }

&nbsp;       }

&nbsp;       ArrayList<Integer>ar=new ArrayList<>();

&nbsp;       ar.add(first0cc);

&nbsp;       at.add(last0cc);

&nbsp;       return ar;

}

&nbsp;   }

}

->it has some error

----------------------------------------------------------------------------------

rotated sorted array means:

&nbsp; sort the array at anywhere in an given array 

ex:

arr=\[1,2,3,4,5,6]

answer:

arr=\[5,6,1,2,3,4]



steps;

->divide into according to the key is called rotation of array

->and divide into 2 parts after rotation

->mainly, if after these 2 steps the array should must be 1 part will be unsorted



->"when you find mid in rotated sorted array,side will be sorted for sure "



brief explaination :





==>if (a\[i]<a\[mid]):left is sorted

==>if (a\[mid]<a\[j]):right is sorted 

&nbsp;



in general:

&nbsp;        O(logn)+O(n)=O(1)  \*\*o(n) is the best one\*\*

&nbsp;        O(nlogn)+most notaion = \\(O(n\\log n)\\)



-----------------------------------------------------------------------------------------------------------------------------

2 3 4 5 6 7 8 9 1 2 3

the bitonic point =transition=maximum value=9

Bitonic Point is a modified binary search

&nbsp;

------------

just run it :

def indexof(n,target):

&nbsp;   for i in n:

&nbsp;      if i in n:

&nbsp;         print(n.index(target))

&nbsp;         return

&nbsp;   else:

&nbsp;         print(-1)

&nbsp;         return

n=\[1,2,3,4,5,6,7,8]

target=4

print(indexof())















