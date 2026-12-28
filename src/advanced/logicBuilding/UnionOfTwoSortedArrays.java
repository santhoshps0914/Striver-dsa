package advanced.logicBuilding;

import java.util.*;

public class UnionOfTwoSortedArrays {

    static void main(String[] args) {

      //  int[] arr = {1, 2, 3, 4, 5};
      //  int[] arr2 = {1,2,7};

        int[] arr = {1, 2, 2, 3, 3, 3};
        int[] arr2 = {2, 3, 3, 4, 5, 7};

    //    int[] unionArray = unionArray(arr,arr2);
        int[] unionArray = optimalApproachUnionArray(arr,arr2);

        System.out.println("After merging two union sorted arrays: "+ Arrays.toString(unionArray));

    }

    private static int[] unionArray(int[] arr, int[] arr2) {

        Set<Integer> set = new TreeSet<>();

        for (int num : arr){
            set.add(num);
        }

        for (int num : arr2){
            set.add(num);
        }

        System.out.println(set);

        return set.stream().mapToInt(Integer::intValue).toArray();


    }

    private static int[] optimalApproachUnionArray(int[] arr1, int[] arr2){

        List<Integer> list = new ArrayList<>();

        int i = 0; int  j = 0;

        while (i< arr1.length && j< arr2.length){

            /*check in array1 and add to list*/
            if (arr1[i]<=arr2[j]){
                if (list.isEmpty() || list.get(list.size()-1)!=arr1[i]){
                    list.add(arr1[i]);
                }
                i++;
            } else {
                /*else check in array2 and add to list*/
                if (list.isEmpty() || list.get(list.size()-1)!=arr2[j]) {
                    list.add(arr2[j]);
                }
                j++;
            }
        }

        /*add remaining element in nums1*/
        while (i<arr1.length){
            if (list.isEmpty() || list.get(list.size()-1)!=arr1[i])
            {
                list.add(arr1[i]);
            }
                i++;
        }
        /*add remaining element in nums2*/
        while (j< arr2.length){
            if (list.isEmpty() || list.get(list.size()-1)!=arr2[j]){
                list.add(arr2[j]);
            }
                j++;
        }


        return list.stream().mapToInt(Integer::intValue).toArray();
    }

}
