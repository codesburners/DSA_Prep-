package binarySearch;

import java.util.Scanner;

public class Pick_highest_or_smallest {

    public static void main(String[] args) {

        Scanner s1=new Scanner(System.in);
        System.out.println("Enter the number");

        int n=s1.nextInt();

        System.out.println("Enter the pick number");
        int pick=s1.nextInt();

        int ans=pickNum(n,pick);
        System.out.println("The picked number is: "+ans);
    }

    static int pickNum(int n,int pick)
    {
        int low=1;
        int high=n;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(mid<pick)
            {
                low=mid+1;
            }
            else if(mid>pick){
                high=mid-1;
            }
            else{
                return mid;
            }

        }
        return -1;
    }

}
