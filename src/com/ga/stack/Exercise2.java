package com.ga.stack;

public class Exercise2 {
    public static void main(String[] args) {
        String balanced = "a{b[c{a}b]c}";
        String unbalanced = "a{{b[c(z))c]rf}";
        System.out.println(checkBalanced(balanced));
        System.out.println(checkBalanced(unbalanced));
    }

    public static boolean checkBalanced(String input){
        SingleArrayStack stack = new SingleArrayStack(input.length());
        for(int i = 0; i<input.length(); i++){
            switch (input.charAt(i)){
                case '{':
                    stack.push('{');
                    break;
                case '[':
                    stack.push('[');
                    break;
                case '(':
                    stack.push('(');
                    break;
                case '}':
                    if(stack.top() == '{'){
                        stack.pop();
                    }else{
                        return false;
                    }
                    break;
                case ']':
                    if(stack.top() == '['){
                        stack.pop();
                    }else{
                        return false;
                    }
                    break;
                case ')':
                    if(stack.top() == '('){
                        stack.pop();
                    }else{
                        return false;
                    }
                    break;
            }
        }
        return true;
    }
}
