class Solution {
    public void reverseArray(int arr[]) {
        // code here
        int left = 0;
        int right = arr.length -1;
        while(left<right){
            swap(arr,left,right);
            left++;
            right--;
        }
    }
    
    public void swap(int arr[],int a,int b){
        int temp = arr[a];
        arr[a]=arr[b];
        arr[b]= temp;
    }
}