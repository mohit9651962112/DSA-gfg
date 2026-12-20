class Solution {
    void segregate0and1(int[] arr) {
        int low =0;
        int mid =0;
        int high = arr.length-1;
        while(mid<=high){
            if(arr[mid]==0){
                swap(arr,low,mid);
                low++;
                mid++;
            }else if(arr[mid]==1){
                mid++;
            }else{
                swap(arr,mid,high);
                high--;
            }
        }
        
    }
    public void swap(int arr[] ,int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
        
    }
}
