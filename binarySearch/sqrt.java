package binarySearch;

public class sqrt {

    public static void main(String[] args) {

        int x=1;
        int res=Sqrt(x);
        System.out.println(res);
    }

    static int Sqrt(int x)
    {
        int low=1;
        int high=x;
        int ans=0;

        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(mid<0)
            {
                return x;
            }
            else if(mid<=x/mid)
            {
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
    }
}
