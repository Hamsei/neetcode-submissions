class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> results = new Stack<>();
        int finalResult = 0;
        for(int i = 0; i < operations.length; i ++){

            String operation = operations[i];

            if(operation.equals("+")){
                int result = results.peek() + results.get(results.size()-2);
                finalResult += result;
                results.push(result);
            }else if(operation.equals("D")){
                int result = results.peek() * 2;
                finalResult += result;
                results.push(result);
     
            }else if(operation.equals("C")){
                int number = results.pop();
                finalResult -= number;

            }else{
                int number = Integer.parseInt(operation);
                finalResult += number;
                results.push(number);
            }

        }

        return finalResult;

    }
}