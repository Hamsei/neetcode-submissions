class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> numbers = new Stack<>();

        for(String s : tokens){
            if(s.equals("+")){
                int firstNum = numbers.pop();
                int secondNum = numbers.pop();
                int result = firstNum + secondNum;
                numbers.push(result);
                
            }else if(s.equals("-")){
                int firstNum = numbers.pop();
                int secondNum = numbers.pop();
                int result = secondNum - firstNum;
                numbers.push(result);

            }else if(s.equals("*")){
                int firstNum = numbers.pop();
                int secondNum = numbers.pop();
                int result = firstNum * secondNum;
                numbers.push(result);

            }else if(s.equals("/")){
                int firstNum = numbers.pop();
                int secondNum = numbers.pop();
                int result = secondNum / firstNum;
                numbers.push(result);

            }else{
                int number = Integer.parseInt(s);
                numbers.push(number);
            }
        }

        return numbers.pop();
        
    }
}
