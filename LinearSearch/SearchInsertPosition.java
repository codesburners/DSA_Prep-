package LinearSearch;

public class SearchInsertPosition {
    public static void main(String[] args) {
        int [] numbers={1,3,5,6};
        int target=7;

        int res=searchInsert(numbers,target);
        System.out.print("Printing the index where the target is found or can be inserted---->");
        System.out.println(res);

    }

    private static int searchInsert(int[] numbers, int target) {
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]==target)
            {
                return i;
            }
            else if(numbers[i]>target)
            {
                return i;
            }
        }
        return numbers.length+1;
    }
}
