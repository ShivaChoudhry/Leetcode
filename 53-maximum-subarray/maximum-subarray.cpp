class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int ans=nums[0];
        int bestending=nums[0];

        for(int i=1; i<nums.size(); i++){
            int value1= bestending+nums[i];
            int value2= nums[i];
            bestending=max(value1, value2);
            ans=max(bestending,ans);
        }
        return ans;
    }
};