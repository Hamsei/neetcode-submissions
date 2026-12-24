class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> numbers = new Stack<>();

        for(String s : tokens){
            if(!s.equals("+") && !s.equals("-") && !s.equals("*") && !s.equals("/")){
                int number = Integer.parseInt(s);
                numbers.push(number);
                continue;
            }

            int firstNum = numbers.pop();
            int secondNum = numbers.pop();
            
            if(s.equals("+")){
                int result = firstNum + secondNum;
                numbers.push(result);
            }
            else if(s.equals("-")){
                int result = secondNum - firstNum;
                numbers.push(result);

            }else if(s.equals("*")){
                int result = firstNum * secondNum;
                numbers.push(result);
            }else if(s.equals("/")){
                int result = secondNum / firstNum;
                numbers.push(result);

            }
        }

        return numbers.pop();
        
    }
}
