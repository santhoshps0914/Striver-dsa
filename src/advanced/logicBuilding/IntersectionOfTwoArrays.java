package advanced.logicBuilding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntersectionOfTwoArrays {

    static void main(String[] args) {

        int[] arr1= {1, 2, 2, 3, 3, 3,5};
        int[] arr2 = {2, 3, 3, 4, 5, 7};

        int[] result = intersectionArray(arr1,arr2);

        System.out.println("Result of Intersection Arrays is: "+Arrays.toString(result));


    }

    private static int[] intersectionArray(int[] arr1, int[] arr2) {

        int i = 0, j = 0;

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        List<Integer> list = new ArrayList<>();

        while (i<arr1.length && j< arr2.length){

            if (arr1[i]==arr2[j]){
                list.add(arr1[i]);
                i++;j++;
            }else if(arr1[i]<arr2[j]){
                i++;
            }else{
                j++;
            }
        }

        return list.stream().mapToInt(Integer::intValue).toArray();

    }

}
