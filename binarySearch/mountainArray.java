package binarySearch;

public class mountainArray {

    public static void main(String[] args) {
        int[] arr={0,5,3,1};

        int ans=PeakIndex(arr);
        System.out.println("The peak element "+arr[ans]+" is at index:"+ans);
    }

    static int PeakIndex(int[] arr)
    {
        int start=0;
        int end= arr.length-1;
        while(start<end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1])
            {
                end=mid;
            }
            /*else if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }*/ // to reduce the complexity we can remove the else if part and can have only the else part

            else{
                start=mid+1;
            }
        }
        return start;

    }

}
