package intermediate;

public class KadanesAlgorithm {

    static void main(String[] args) {

        int[] arr = {2, 3, 5, -2, 7, -4};

        int maxSum = maxSubArray(arr);

        System.out.println("max sub array :: "+maxSum);

    }

    private static int maxSubArray(int[] arr) {

        int finalMax = arr[0];

        int currentMax = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currentMax = Math.max(arr[i],arr[i]+currentMax);

            finalMax = Math.max(currentMax,finalMax);

        }

        return finalMax;


    }
}
