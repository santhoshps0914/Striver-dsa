package sorting;

import java.util.Arrays;

public class SortUtility {

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void print(String str, int[] arr){
        System.out.println(str+" : "+ Arrays.toString(arr));
    }

    public static void beforeSortPrint(int[] arr){
        print("Before sorting",arr);
    }

    public static void AfterSortPrint(int[] arr){
        print("After sorting",arr);

    }



}
