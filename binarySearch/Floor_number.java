package binarySearch;

public class Floor_number {

    public static void main(String[] args) {
        int[] arr={2,3,5,9,14,16,18};
        int target=17;
        int res=Floor_Search(arr,target);
        System.out.println("index of an element-->"+res);
        System.out.println("Element-->"+arr[res]);
    }

    public static int Floor_Search(int[] arr, int target)
    {
        int start=0;
        int end=arr.length-1;
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]<target)
            {
                start=mid+1;
            }
            else{
                end=mid-1;
            }

            if(arr[mid]==target)
            {

                return mid;


            }
        }
        return end;
    }
}
