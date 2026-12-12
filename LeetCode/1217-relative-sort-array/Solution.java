
// class Solution {
//     public int[] relativeSortArray(int[] arr1, int[] arr2) {

//         int[] freq = new int[1001];

//         // Step 1: Count frequency
//         for (int num : arr1) {
//             freq[num]++;
//         }

//         int index = 0;

//         // Step 2: Follow arr2 order
//         for (int num : arr2) {

//             while (freq[num] > 0) {
//                 arr1[index] = num;
//                 index++;
//                 freq[num]--;
//             }
//         }

//         // Step 3: Remaining elements in ascending order
//         for (int i = 0; i < freq.length; i++) {

//             while (freq[i] > 0) {
//                 arr1[index] = i;
//                 index++;
//                 freq[i]--;
//             }
//         }

//         return arr1;
//     }
// }

  



import java.util.*;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for (int num : arr1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int index = 0;

        // Step 2: Follow arr2 order
        for (int num : arr2) {

            int count = map.get(num);

            while (count > 0) {
                arr1[index] = num;
                index++;
                count--;
            }

            map.remove(num);
        }

        // Step 3: Remaining elements sort
        List<Integer> list = new ArrayList<>();

        for (int key : map.keySet()) {
            int count = map.get(key);

            while (count > 0) {
                list.add(key);
                count--;
            }
        }

        Collections.sort(list);

        // Step 4: Add remaining elements
        for (int num : list) {
            arr1[index] = num;
            index++;
        }

        return arr1;
    }
}
