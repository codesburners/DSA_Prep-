package binarySearch;

public class findInMountainArray {
    public static void main(String[] args) {

        int arr[] ={0,5,3,1};
        int target=1;



            int ans=search(arr,target);
        System.out.println("The answer is : "+ans);


    }
    static int search(int[] arr,int target)
    {
        int peak=peakElement(arr);
        System.out.println(arr[peak]);
        //First try
        int firstTry=orderAgnosticBinarySearch(arr,target,0,peak);
        if(firstTry!=-1)
        {
            return firstTry;
        }
        int secondTry=orderAgnosticBinarySearch(arr,target,peak+1,arr.length-1);
        return secondTry;
    }

    // Finding peak element in an mountain array

    static int peakElement(int[] arr)
    {
        int start=0;
        int end=arr.length-1;
        while(start<end)
        {
            int mid=start+(end-start)/2;
             if(arr[mid]>arr[mid+1])
             {
                 end=mid;
             }
             else{
                 start=mid+1;
             }
        }
        return start;
    }

    static int orderAgnosticBinarySearch(int[] arr,int target,int start,int end)
    {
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
                if(arr[mid]<target)
                {
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
            else{
                if(arr[mid]>target)
                {
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
        }
        return -1;
    }
}
