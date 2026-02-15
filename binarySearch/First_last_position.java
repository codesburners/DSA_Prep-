package binarySearch;

public class First_last_position {

    public static void main(String[] args) {

        int[] arr={5,7,7,8,8,10};
        int target=7;
        int[] ans=FirsrAndLastPosition(arr,target);
        System.out.println(ans[0]+"--->"+ans[1]);
    }

    public static int[] FirsrAndLastPosition(int[] arr,int target)
    {

        int[] ans={-1,-1};
        ans[0]=searchrange(arr,target,true);
        ans[1]=searchrange(arr,target,false);
        return ans;

    }

    public static int searchrange(int[] arr,int target,boolean isFirtOccurence)
    {
        int ans=-1;
        int start=0;
        int end=arr.length-1;
        //find first occurence
        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]<target){
                start=mid+1;
            }
            else if(arr[mid]>target)
            {
                end=mid-1;
            }
            else{
                ans=mid;
                if(isFirtOccurence)
                {
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        }
        return ans;
    }

}


