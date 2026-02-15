package binarySearch;

public class InfiniteArray {

    public static void main(String[] args) {

        int[] arr={2,3,5,6,7,8,10,11,12,15,20,23,30,35,36,39,38,40,45,50,55,60,65,70,75,80,85,90,95};
        int target=45;
        int ans = lengthOfBinary(target,arr);
        System.out.println(ans);
    }

    static int lengthOfBinary(int target,int[] arr)
    {
        int start=0;
        int end=1;
        while(target>arr[end])
        {
            int temp=end+1;
            // Doubling the size of the chunk by doubling the end
            end = Math.min(end + (end - start + 1) * 2, arr.length - 1);
            start=temp;
        }
        return binarySearch(target,arr,start,end);
    }

    static int binarySearch(int target,int[] arr,int start,int end)
    {
        while(start<=end)
        {
            int mid=start+(end-start)/2;

            if(target<arr[mid])
            {
                end=mid-1;
            } else if (target>arr[mid]) {

                start=mid+1;

            }
            else{
                return mid;
            }
        }
        return -1;
    }
}
