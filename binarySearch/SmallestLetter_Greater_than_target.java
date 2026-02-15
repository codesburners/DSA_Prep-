package binarySearch;

public class SmallestLetter_Greater_than_target {
    public static void main(String[] args) {
        char[] letter={'c','f','j'};
        char target='a';
        char res=SmallestElementGreaterThan(letter,target);
        System.out.println(res);
    }

    static char SmallestElementGreaterThan(char[] letter,char target)
    {
        int start=0;
        int end=letter.length-1;

        while(start<=end)
        {
            int mid=start+(end-start)/2;
            if(letter[mid]<=target)
            {
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }

        return letter[start%letter.length];
    }
}
