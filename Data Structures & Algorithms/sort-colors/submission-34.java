class Solution {
    public void sortColors(int[] nums) {
        int[] colors = new int[3];
        for(int num : nums) {
            colors[num]++;
        }
        int j = 0;
        for(int i = 0; i < 3; i++) {
            while(colors[i]-- > 0) {
                nums[j++] = i;
            }
        }
    }
}

// class Solution {
//     public void sortColors(int[] nums) {
//         int N = nums.length;
//         int l = 0, r = N - 1, m = 0;
//         while(m <= r) {
//             if(nums[m] == 0) {
//                 swap(nums, l, m);
//                 l++;
//             } else if(nums[m] == 2) {
//                 swap(nums, m, r);
//                 r--;
//                 m--;
//             }
//             m++;
//         }
//     }
//     private void swap(int[] nums, int i, int j) {
//         int tmp = nums[i];
//         nums[i] = nums[j];
//         nums[j] = tmp;
//     }
// }