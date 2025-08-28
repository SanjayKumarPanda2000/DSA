class LowerBound{
    static int lowerBound(int arr[], int x){
        int lo=0, high=arr.length-1;
        int lb=arr.length;
        while(lo<=high){
            int mid=(high-lo)/2+lo;
            if(arr[mid]>=x){
                lb=mid;
                high=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        return lb;
    }
    public static void main(String[] args){
        int arr[] = {10,20,30,30,40,50,60,70};
        int x=25;
        int lb = lowerBound(arr, x);
        System.out.println("Lower Bound of "+x+" is at index: "+lb);
    }
}