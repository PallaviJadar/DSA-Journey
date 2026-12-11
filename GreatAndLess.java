
import java.util.*;
public class GreatAndLess {

    public static int[] getGreatLessNum(int nums[]) {

        // Handle null or empty input
        if (nums == null || nums.length == 0) {
            return new int[]{};
        }

        // j points to the next position where a matching number is stored
        int j = 0;

        // Traverse the entire input array
        for (int i = 0; i < nums.length; i++) {

            // Check if the number is greater than 50 and less than 100
            if (nums[i] > 50 && nums[i] < 100) {

                // Move the matching number to the beginning of the array
                nums[j] = nums[i];

                // Move to the next available position
                j++;
            }
        }

        // Return only the first j elements
        // Arrays.copyOf() creates a new array containing those elements
        return Arrays.copyOf(nums, j);
    }

    public static void main(String[] args) {

        int nums[] = {45, 67, 100, 52, 99, 120, 50};

        // Call the method and store the returned array
        int ans[] = getGreatLessNum(nums);

        // Print the array contents
        System.out.println(Arrays.toString(ans));
    }
}
//======================================================
// import java.util.Arrays;
// public class GreatAndLess {
//       public static int[] getGreatLessNum(int nums[])
//         {
//             if(nums == null||nums.length == 0)
//             {
//                 return new int[]{};
//             }
//             int[] result = new int[nums.length];
//             int count = 0;
//             for(int i = 0;i<nums.length;i++)
//             {
//                 if(nums[i]>50 && nums[i]<100)
//                 {
//                     result[count] = nums[i];
//                     count++;
//                 }
                
//             }
//             // return result; o/p->[67, 52, 99, 0, 0, 0, 0] 
//             return Arrays.copyOf(result, count);
//             //[67, 52, 99]
            
//         }
//     public static void main(String[] args) {
//       int nums[] = {45, 67, 100, 52, 99, 120, 50};
//       int ans[] = getGreatLessNum(nums);
//       System.out.println(Arrays.toString(ans));
//     }
// }

//==============================================

// import java.util.ArrayList;
// import java.util.Arrays;

// public class GreatAndLess {
//       public static int[] getGreatLessNum(int nums[])
//         {
//             if(nums == null||nums.length == 0)
//             {
//                 return new int[]{};
//             }
//             ArrayList<Integer> result = new ArrayList<>();
            
            
//             for(int i = 0;i<nums.length;i++)
//             {
//                 if(nums[i]>50 && nums[i]<100)
//                 {
//                     result.add(nums[i]);
                   
//                 }
                
//             }
//             // return result; o/p->[67, 52, 99, 0, 0, 0, 0] 
//             return result.stream().mapToInt(Integer::intValue).toArray();
//             //[67, 52, 99]
            
//         }
//     public static void main(String[] args) {
//       int nums[] = {45, 67, 100, 52, 99, 120, 50};
//       int ans[] = getGreatLessNum(nums);
//       System.out.println(Arrays.toString(ans));
//     }
// }
