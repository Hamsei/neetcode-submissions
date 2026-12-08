class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for(String s : strs){
            result.append(s.length()).append("#").append(s);
        }

        return result.toString();
    }

    public List<String> decode(String str) {
        

        int pointer = 0;
        List<String> resultString = new ArrayList<>();

        while(pointer < str.length()){

            int j = pointer;

            while(str.charAt(j) != '#'){
                j++;
            }

            int length = Integer.parseInt(str.substring(pointer,j));
            String word = str.substring(j + 1, j +1 + length);
            resultString.add(word);

            pointer = j +1 + length;

        }

        return resultString;

    }
}
