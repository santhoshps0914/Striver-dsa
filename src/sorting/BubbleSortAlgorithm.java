package sorting;

public class BubbleSortAlgorithm {

    static void main() {
        int[] arr = {7, 4, 1, 5, 3};

        SortUtility.beforeSortPrint(arr);

        int[] result_array = bubbleSort(arr);

        SortUtility.AfterSortPrint(result_array);

    }

    private static int[] bubbleSort(int[] arr) {

        for (int i = 0; i< arr.length-1;i++){
            for (int j = i+1; j < arr.length-1; j++) {
                if (arr[i]>arr[j]) SortUtility.swap(arr,i,j);
            }
        }

        return arr;

    }

 /*
 * Bubble sort aims to provide for each iteration largest element will be at last
 * so we will consider the largest element array portion as sorted.
 *
 * but in the case of selection sort this is reverse in selection sort we make the smallest element as sorted
 *
 * Time complexity is O(n2)
 *
 * */

}

