class Solution {
    int lowerBound(int[] arr, int target) {
        // code here
        if(arr[0]>=target){
            return 0;
        }
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<target && arr[i+1]>=target){
                return i+1;
            }
        }  
        return arr.length;
    }
}
