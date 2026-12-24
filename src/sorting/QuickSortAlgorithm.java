package sorting;

import java.util.Random;

public class QuickSortAlgorithm {
    private static final Random random = new Random();
    static void main(String[] args) {
        int[] arr = {9,6,1,3,2,7,5};
        SortUtility.beforeSortPrint(arr);

        quickSort(arr,0,arr.length-1);

        SortUtility.AfterSortPrint(arr);

    }

    private static void quickSort(int[] arr, int low, int high) {

        if (low<high){
            /*find partition index*/
            int pivotIndex = low + random.nextInt(high - low + 1);
            int paIndex = sort(arr,low,high,pivotIndex);
            quickSort(arr,low,paIndex-1);
            quickSort(arr,paIndex+1,high);

        }

    }

    private static int sort(int[] arr, int low, int high, int pivotIndex) {

        SortUtility.swap(arr,pivotIndex,high);

        int pivot = arr[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {
                i++;
                SortUtility.swap(arr, i, j);
            }
        }

        SortUtility.swap(arr, i + 1, high);

        return i + 1;
    }
}

/*
*   Selecting pivot element
*   1) All element smaller than pivot go to left
*   2) All element larger than pivot go to right
*
* */