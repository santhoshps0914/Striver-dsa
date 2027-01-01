package intermediate;

import java.util.*;

public class MajorityElementII {

    static void main(String[] args) {

        int[] arr = {1, 2, 1, 1, 3, 2, 2, 3};

        List<Integer> majorityList = findMajority(arr);

        System.out.println("majority in the list is for n/3 majority is :: "+majorityList);

    }

    private static List<Integer> findMajority(int[] arr) {

        int majority = arr.length/3;
        Map<Integer,Integer> map = new HashMap<>();

        for (int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        List<Integer> list = new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            int keyNum = entry.getKey();
            int valFreq = entry.getValue();
            if (valFreq>majority){
                list.add(keyNum);
            }
        }

        Collections.sort(list);

        return list;


    }

}
