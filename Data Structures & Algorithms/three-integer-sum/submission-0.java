class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> resultList = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i >= 1 && nums[i] == nums[i - 1]) {
                continue;
            }

            int first = nums[i];
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = first + nums[left] + nums[right];

                if (sum == 0) {
                    List<Integer> currentList = new ArrayList<>();
                    currentList.add(first);
                    currentList.add(nums[left]);
                    currentList.add(nums[right]);

                    resultList.add(currentList);

                    left++;
                    right--;

                    // Skip duplicate second numbers
                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Skip duplicate third numbers
                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    // We need a larger sum
                    left++;
                } else {
                    // We need a smaller sum
                    right--;
                }
            }
        }

        return resultList;
    }
}