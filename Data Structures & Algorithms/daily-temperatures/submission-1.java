class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> stack = new Stack();

        int [] results = new int [temperatures.length];

        for(int i = 0; i < temperatures.length; i ++){

            int currentTemp = temperatures[i];

            while(!stack.isEmpty() && currentTemp > temperatures[stack.peek()]){

                int indexPreviousTemp = stack.pop();
                int daysAfter = i - indexPreviousTemp;

                results[indexPreviousTemp] = daysAfter;
                
            }

            stack.push(i);
        }

        return results;

        
    }
}
