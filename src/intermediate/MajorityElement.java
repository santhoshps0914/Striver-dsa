package intermediate;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

    static void main(String[] args) {

        //int[] arr = {7,7,1,6,2,3,0,8};

        int[] arr = {6,2,6};

        int majorityElement = findMajorityElement(arr);

        System.out.println("Majority element is: "+majorityElement);

    }

    private static int findMajorityElement(int[] arr) {

        int majoritySize = (arr.length)/2;


        HashMap<Integer,Integer> map = new HashMap<>();

        for (int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        System.out.println(map);
        int MAX_FREQ = 0;
        int VAL = Integer.MAX_VALUE;

        for (Map.Entry<Integer,Integer> entry : map.entrySet()){

            int key = entry.getKey();
            int value = entry.getValue();

            if (value>majoritySize){
                return key;
            }
            if (value>=MAX_FREQ) {
                MAX_FREQ = value;
                VAL = key;
            }

        }

        return VAL;

    }


}
