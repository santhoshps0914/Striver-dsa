package sorting;

import java.util.ArrayList;
import java.util.List;

public class MergeSortAlgorithm {

    static void main(String[] args) {

        int[] arr = { 5, 4, 3, 2, 1, 8, 75, 32, 45, 65, 43, 11};

        SortUtility.beforeSortPrint(arr);

        int[] sortedArr = mergeSort(arr,0,arr.length-1);

        SortUtility.AfterSortPrint(sortedArr);

    }

    private static int[] mergeSort(int[] arr, int left, int right) {

        if (left < right) {
            int mid = left+(right-left)/2;
            mergeSort(arr,left,mid);
            mergeSort(arr,mid+1,right);
            merge(arr,left,mid,right);
        }

        return arr;

    }

    private static void merge(int[] arr, int low, int mid, int high) {

        List<Integer> list = new ArrayList<>();

        int left = low;
        int right = mid+1;

        /*Compare left array and right array and add it into the list*/
        while (left<=mid && right<=high){
            if (arr[left]<=arr[right]){
                list.add(arr[left]);
                left++;
            }
            else{
                list.add(arr[right]);
                right++;
            }
        }

        /*Add all the remaining elements from left to the list*/
        while (left<=mid){
            list.add(arr[left]);
            left++;
        }

        /*Add all the remaining elements from right to the list*/
        while (right<=high){
            list.add(arr[right]);
            right++;
        }

        /*transfer all the elements back to the array*/
        for (int i = low; i<=high; i++){
            arr[i] = list.get(i-low);
        }

    }

}

/*
*   Merge SORT Time complexity is O(nlogn)
*   but space complexity is O(n) since we are using an extra array to store an element
* */