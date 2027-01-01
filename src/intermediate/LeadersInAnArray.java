package intermediate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInAnArray {

    static void main(String[] args) {

        int[] arr = {1, 2, 5, 3, 1, 2};

        List<Integer> leaderList = findLeadersOptimalApproach(arr);

        System.out.println("Leader list :: "+leaderList);

    }

    private static List<Integer> findLeadersBruteForce(int[] arr) {

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            boolean leader = true;
            for (int j = i+1; j < arr.length; j++) {
                    if (arr[j]>arr[i]) {
                        leader = false;
                        break;
                    }
                }
                if (leader) list.add(arr[i]);
            }
        return list;
    }

    private static List<Integer> findLeadersOptimalApproach(int[] arr){

        List<Integer> list = new ArrayList<>();

        int max_leader = Integer.MIN_VALUE;
        for (int i = arr.length-1; i>=0 ; i--) {
            if (arr[i]>max_leader){
                max_leader = arr[i];
                list.add(max_leader);
            }
        }
       /* Collections.reverse(list); till java 21*/

        return list.reversed();
    }
}

/*


```
A leader in an array is an element whose value is strictly greater than all elements to its right in the given array.
The rightmost element is always a leader.
The elements in the leader array must appear in the order they appear in the nums array.
Example 1:

Input: nums = [1, 2, 5, 3, 1, 2]

Output: [5, 3, 2]

Explanation:

2 is the rightmost element, 3 is the largest element in the index range [3, 5],
5 is the largest element in the index range [2, 5]

Example 2:

Input: nums = [-3, 4, 5, 1, -4, -5]

Output: [5, 1, -4, -5]

Explanation:

-5 is the rightmost element, -4 is the largest element in the index range [4, 5],
1 is the largest element in the index range [3, 5] and 5 is the largest element in the range [2, 5]




// Brute Force approach used : O(N2)



 */