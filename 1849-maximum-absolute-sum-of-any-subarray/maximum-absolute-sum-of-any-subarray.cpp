class Solution {
public:
    int maxAbsoluteSum(vector<int>& nums) {
        int bestending = nums[0];
        int worstending = nums[0];
        int ans = abs(nums[0]);

        for (int i = 1; i < nums.size(); i++) {
            bestending = max(nums[i], bestending + nums[i]);
            worstending = min(nums[i], worstending + nums[i]);
            ans = max({ans, bestending, abs(worstending)});
        }

        return ans;
    }
};