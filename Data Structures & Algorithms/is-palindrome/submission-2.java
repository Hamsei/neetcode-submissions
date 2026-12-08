class Solution {
    public boolean isPalindrome(String s) {
    if (s == null) return false;

    char[] array = s
            .replaceAll("[^A-Za-z0-9]", "") // keep only letters and digits
            .toLowerCase()
            .toCharArray();

    int left = 0;
    int right = array.length - 1;

    while (left < right) {
        if (array[left] != array[right]) {
            return false;
        }
        left++;
        right--;
    }

    return true;
    }
}
