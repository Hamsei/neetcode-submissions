class Solution {
    public boolean isHappy(int n) {

        Set<Integer> seenNumbers = new HashSet<>();
        while(n != 1  && !seenNumbers.contains(n)){
            seenNumbers.add(n);
            int result = 0;
            while((n >= 10)){
                result += ((n % 10) * (n % 10));
                n /= 10;
            }
            result += ((n % 10) * (n % 10));


            n = result;

        }

        if(n == 1){
            return true;
        }
        return false;
        
    }
}
