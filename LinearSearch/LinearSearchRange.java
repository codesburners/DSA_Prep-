package LinearSearch;

public class LinearSearchRange {


    public static void main(String[] args) {
        int [] nums={34, 56, 23, 89, 12, 67, 45, 90, 11, 78};
        int target=90;
        int start=3;
        int end=8;

        int res=LinearSearchInRange(nums,target,start,end);
        System.out.print("Printing index of the target element in the given range---->");
        System.out.println(res);

    }

    static int LinearSearchInRange(int [] arr,int target,int start,int end)
    {
        if(target==0)
        {
            return -1;
        }
        for(int i=start;i<end;i++)
        {
            if(arr[i]==target)
            {
                return i;
            }
        }
        return -1;
    }
}
