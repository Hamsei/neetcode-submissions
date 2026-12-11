class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        s = s.toLowerCase();


        while(left < right){
            char cLeft = s.charAt(left);
            char cRight = s.charAt(right);
            if(!Character.isLetterOrDigit(cLeft)){
                left ++;
                continue;
            }

            if(!Character.isLetterOrDigit(cRight)){
                right --;
                continue;
            }

            if(cLeft != cRight){
                return false;
            }

            left ++;
            right --;
        }

        return true;
    }
    
}
