package intermediate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReArrangeArrayElementsBySign {

    static void main(String[] args) {

        int[] arr = {3,1,-2,-5,2,-4};

      //  int[] resultArray = reArrangeArray(arr);

        int[] resultArray = reArrangeArrayOptimal(arr);

        System.out.println(Arrays.toString(resultArray));


    }

    private static int[] reArrangeArray(int[] arr) {

        List<Integer> positiveList = new ArrayList<>();
        List<Integer> negativeList = new ArrayList<>();
        int[] resultArr = new int[arr.length];

        for (int num : arr){
            if (num > 0) {
                positiveList.add(num);
            } else negativeList.add(num);
        }

        for (int i = 0; i<arr.length/2; i++){

            resultArr[2*i] = positiveList.get(i);
            resultArr[2*i+1] = negativeList.get(i);

        }
        return resultArr;
    }


    private static int[] reArrangeArrayOptimal(int[] arr){

        int[] resultArray = new int[arr.length];

        int positiveIndex = 0;
        int negativeIndex = 1;

       for(int num : arr){
           if (num<0){
               resultArray[negativeIndex]=num;
               negativeIndex+=2;
           }else {
               resultArray[positiveIndex]=num;
               positiveIndex+=2;
           }
       }


        return resultArray;

    }

}
