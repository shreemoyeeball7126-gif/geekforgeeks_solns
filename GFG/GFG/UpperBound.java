class Solution {
    int upperBound(int[] arr, int target) {
        // code here
        if(arr[arr.length-1]<=target){
                    return arr.length;
                }
                for(int i=arr.length-1;i>0;i--){
                    if(arr[i]>target && arr[i-1]<=target){
                        return (i);
                    }
                }  
                return 0;
    }
}
