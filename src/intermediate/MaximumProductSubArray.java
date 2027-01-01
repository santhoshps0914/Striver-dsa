package intermediate;

public class MaximumProductSubArray {

    static void main() {

      //  int[] arr = {4, 5, 3, 7, 1, 2};
        int[] arr = {1, -2, 3, 4, -4, -3};
        
        int maxProduct = maximumProductSubArray(arr);

        System.out.println(maxProduct);
    }

    private static int maximumProductSubArray(int[] arr) {

        if(arr.length-1==0) return arr[arr.length-1]; //edge case

        int leftProduct = 1;
        int rightProduct = 1;
        int finalAnswer = 0;

        for (int i = 0; i < arr.length; i++) {
            leftProduct = leftProduct == 0 ? 1 : leftProduct;
            rightProduct = rightProduct == 0 ? 1 : rightProduct;

            leftProduct*=arr[i];
            rightProduct*=arr[arr.length - 1 - i];

            finalAnswer = Math.max(finalAnswer,Math.max(leftProduct,rightProduct));

        }

        return finalAnswer;
    }


}

/*Refer Kadanes algorithm*/