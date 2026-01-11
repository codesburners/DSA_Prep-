package LinearSearch;

public class MaxAndMin {
    public static void main(String[] args) {
        int [] numbers={34, 56, 23, 89, 12, 67, 45};

        int max= maxInArray(numbers);

        System.out.println("Maximum value in the array is---->"+max);

        int min=MinInArray(numbers);
        System.out.println("Minimum value in the array is---->"+min);
    }

    private static int MinInArray(int[] numbers) {

        int min=Integer.MAX_VALUE;
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]<min)
            {
                min=numbers[i];
            }
        }
        return min;
    }

    private static int maxInArray(int[] numbers) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i]>max)
            {
                max=numbers[i];
            }
        }
        return max;
    }
}
