class Solution {
public:
    int maxProduct(vector<int>& nums) {
        int maxending=nums[0];
        int minending=nums[0];
        int ans=nums[0];
        for (int i=1; i<nums.size(); i++){
            int val1=maxending*nums[i];
            int val2=minending*nums[i];
            int val3=nums[i];

            maxending=max(val3,max(val1,val2));
            minending=min(val3, min(val1,val2));

            ans=max(ans,maxending);
            
        }
        return ans;
    }
};