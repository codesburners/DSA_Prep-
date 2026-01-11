package LinearSearch;

public class LinearSearch {

    public static void main(String[] args) {
        int []  numbers={34, 56, 23, 89, 12, 67, 45};
        int target=67;

        int res=linearSearch(numbers,target);
        System.out.print("Printing index of the target element---->");
        System.out.println(res);

        System.out.print("Printing the target element itself from the array---->");
        System.out.println(linearSearch2(numbers,target));
    }

    // To print the index of the target element in the array

    public static int linearSearch(int[] arr,int target){
        if(target==0)
        {
            return -1;
        }
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                return i;
            }
        }
        return -1;
    }

    // To print the element itself in the array in this we can use enhaced for loop as we are going to iterate through all elements present in the array
    public static int linearSearch2(int[] arr,int target){
        if(target==0)
        {
            return -1;
        }
        for(int i=0;i<arr.length;i++)
        {
            int element=arr[i];
            if(element==target)
            {
                return element;
            }
        }
        return -1;
    }
}
