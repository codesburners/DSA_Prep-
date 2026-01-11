package LinearSearch;

import java.util.Stack;

public class ValidParanthesis {

    public static void main(String[] args) {

       /* Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

        An input string is valid if:

        Open brackets must be closed by the same type of brackets.
        Open brackets must be closed in the correct order.
        Every close bracket has a corresponding open bracket of the same type.*/

        String s = "()[]{}";
        Stack<Object> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch==')') {
                if(!stack.isEmpty() && stack.peek().equals('(')) {
                    stack.pop();
                }
                else {
                    stack.push(ch);
                }

            } else if (ch=='}') {

                if(!stack.empty() && stack.peek().equals('{'))
                {
                    stack.pop();
                }
                else{
                    stack.push(ch);
                }


            }
            else if (ch==']') {

                if(!stack.empty() && stack.peek().equals('['))
                {
                    stack.pop();
                }
                else{
                    stack.push(ch);
                }

            }

        }



        if(stack.isEmpty())
        {
            System.out.println("The given paranthesis is valid");
        }
        else{
            System.out.println("The given paranthesis is not valid");
        }
        System.out.println(stack);
    }


}


