class Solution {
    public int[] replaceElements(int[] arr) {


        for(int i = 0; i < arr.length -1; i ++){

            int greatestNum = 0;

            for(int j = i + 1; j < arr.length; j ++){
                int num = arr[j];

                if(num > greatestNum){
                    greatestNum = num;
                }
            }

            arr[i] = greatestNum;
        }

        arr[arr.length-1] = -1;
        return arr;

    }
}