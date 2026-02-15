package binarySearch;
import java.util.*;
public class TicTac {

    public static void main(String[] args) {
        System.out.println("Enter the size of the array");
        Scanner s1=new Scanner(System.in);
        int n=s1.nextInt();
        String arr[][]=new String[n][n];

        // Initialize the array
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                arr[i][j]=" ";
            }
        }
        print_arr(arr);
        String player="x";
        while (true){

            System.out.println("player "+player+" Enter the row ");
            int row=s1.nextInt();
            System.out.println("player "+player+" Enter the col");
            int col=s1.nextInt();


            if( row<0 || row>=n || col<0 || col>=n)
            {
                System.out.println("Invalid position ");
                continue;
            }


                if(arr[row][col].equals(" ")){

                    arr[row][col]=player;
                    print_arr(arr);


                }
                else{
                    System.out.println("Cells Are already filled");
                }
                if( check_winner(arr,player))
                {
                    System.out.println("Player"+player+"--- wins!!!!!!!!!!");
                    break;
                }

                player = player.equals("x") ? "o" : "x";






        }

    }

    public static void print_arr(String[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print("["+arr[i][j]+"]");

            }
            System.out.println();
        }
    }

    public static boolean check_winner(String [] [] arr,String player)
    {
        // check rows if they are same

        for(int i=0;i< arr.length;i++)
        {
            int count=0;
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[i][j].equals(player))
                {
                    count++;
                }
                if(count==arr[i].length)
                {
                    return true;
                }


            }
        }
        return false;
    }


}
