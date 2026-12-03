class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] solution = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                if ((nums[i] + nums[j] == target) && (i != j)) {
                    solution[0] = i;
                    solution[1] = j;
                    break;
                }
            }
        }
        Arrays.sort(solution);
        return solution;
    }
}
