// https://leetcode.com/problems/create-target-array-in-the-given-order/description/

#include<bits/stdc++.h>
using namespace std;

vector<int> createTargetArray(vector<int> arr, vector<int> target){
    vector<int> nums;
    for(int i = 0; i < arr.size(); i++){
        nums.insert(nums.begin() + target[i], arr[i]);
    }
    return nums;
}

int main(){
    int n;
    cout << "Enter the length of the array :- ";
    cin >> n;
    vector<int> arr(n);
    cout << "Enter the elements of the array :- ";
    for(int i = 0; i < n; i++){
        cin >> arr[i];
    }
    vector<int> target(n);
    cout << "Enter the indexes of the target array :- ";
    for(int i = 0; i < n; i++){
        cin >> target[i];
    }
    vector<int> nums = createTargetArray(arr, target);
    cout << "Result: ";
    for(int num : nums){
        cout << num << " ";
    }
    return 0;
}