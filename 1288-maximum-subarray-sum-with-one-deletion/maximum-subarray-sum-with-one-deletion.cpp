class Solution {
public:
    int maximumSum(vector<int>& arr) {
        int nodelete = arr[0];
        int onedelete = INT_MIN;
        int ans = arr[0];

        for (int i = 1; i < arr.size(); i++) {
            int previousnodelete = nodelete;
            int previousonedelete = onedelete;
            nodelete = max(arr[i], previousnodelete + arr[i]);

            if (previousonedelete == INT_MIN) {
                onedelete = previousnodelete;
            } else {
                onedelete = max(previousnodelete, previousonedelete + arr[i]);
            }

            ans = max({ans, nodelete, onedelete});
        }

        return ans;
    }
};