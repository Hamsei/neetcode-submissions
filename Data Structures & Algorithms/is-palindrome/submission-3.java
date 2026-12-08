class Solution {
    public boolean isPalindrome(String s) {
        char[] array = s
            .replaceAll("[^A-Za-z0-9]", "") // keep only letters and digits
            .toLowerCase()
            .toCharArray();
        int right = array.length -1;
        int left = 0;

        while(left < right){
            if(array[left] != array[right]){
                return false;
            }
            left ++;
            right --;
        }

        return true;
        
    }
}
