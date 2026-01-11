package binarySearch;

public class AgnosticBinarySearch {


    public static void main(String[] args) {
        int arr[]={89,75,64,55,43,32,21,10,5,2,-3,-12,-20};
        int target=43;
        int ans=agnosticBinarySearch(arr,target);
        System.out.println(ans);
    }

    static int agnosticBinarySearch(int[] arr,int target)
    {
        int start=0;
        int end=arr.length-1;

        boolean isAsc=arr[start]<arr[end];

        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]==target)
            {
                return mid;
            }

            if(isAsc)
            {
                if(arr[mid]>target)
                {
                    end=mid-1;

                }
                else{
                    start=mid+1;
                }

            }
            else{
                if(target>arr[mid])
                {
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        }

        return -1;
    }
}
