
Double the First and Make Second Zero

class Solution {
      public ArrayList<Integer> modifyArray(int arr[])  {
        int n=arr.length;
        int temp;
        int nonpointer=0;
        for(int i=0;i<n-1;i++){
            if(arr[i]!=0 && arr[i] == arr[i+1]){
                arr[i]=arr[i]*2;
                arr[i+1]=0;
            }
        }
        
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
            temp=arr[nonpointer];
            arr[nonpointer]=arr[i];
            arr[i]=temp;
            nonpointer++;
        }
        }
        
        ArrayList<Integer> res=new ArrayList<>();
        for(int num:arr){
            res.add(num);
        }
        return res;
    } 
}
/*Input: arr[] = [2, 2, 0, 4, 0, 8] 
Output: [4, 4, 8, 0, 0, 0] 
Explanation: At index 0 and 1 both the elements are the same. So, we change the element at index 0 to 4 and the element at index 1 
is 0 then shift all the zeros to the end of the array [4,4,8,0,0,0].*/