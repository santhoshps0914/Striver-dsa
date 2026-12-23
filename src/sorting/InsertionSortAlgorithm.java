package sorting;

public class InsertionSortAlgorithm {

    static void main() {

        int[] arr = {4,2,45,53,12,54,23};

        SortUtility.beforeSortPrint(arr);
        
        int[] resultArray = insertionSort(arr);

        SortUtility.AfterSortPrint(resultArray);
        
    }

    private static int[] insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i-1;

            while (j>=0 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }

            arr[j+1] = key;
        }

            return arr;

    }


}
