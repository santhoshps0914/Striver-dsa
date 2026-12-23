package sorting;

import java.util.Arrays;

public class SelectionSortAlgorithm {

    static void main() {

        int[] arr = {7, 4, 1, 5, 3};

       SortUtility.beforeSortPrint(arr);

        int[] outputArray  = selectionSortArray(arr);

        SortUtility.AfterSortPrint(outputArray);

    }

    private static int[] selectionSortArray(int[] arr) {

        for (int i = 0; i < arr.length-1; i++) {

            //assuming first element is the smallest
            int minimum = i;

            //find any other minimum element less than assumed minimum
            for (int j = i+1; j < arr.length; j++) {
                if (arr[j]<arr[minimum]) minimum = j;
            }

            //swap it
            SortUtility.swap(arr,minimum,i);
        }

        return arr;
        
    }
/*
* In selection sort We find the smallest element goes first to the array left side of array will be least valued element and sorted
* but in Bubble sort the highest valued element goes to right side of array and is sorted
*
* Time complexity of this algorithms is O(n2)
* */
}
