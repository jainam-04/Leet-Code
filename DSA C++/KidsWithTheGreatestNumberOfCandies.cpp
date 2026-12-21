// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/

#include<bits/stdc++.h>
using namespace std;

vector<bool> kidsWithCandies(vector<int> arr, int extraCandies){
    int maxNum = arr[0];
    vector<bool> nums(arr.size());
    for(int i = 1; i < arr.size(); i++){
        maxNum = max(maxNum, arr[i]);
    }
    for(int i = 0; i < nums.size(); i++){
        if((arr[i] + extraCandies) >= maxNum){
            nums[i] = true;
        }
        else{
            nums[i] = false;
        }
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
    int extra;
    cout << "Enter the number of extra candies :- ";
    cin >> extra;
    vector<bool> nums = kidsWithCandies(arr, extra);
    cout << "Result: ";
    for(int i = 0; i < nums.size(); i++){
        if(nums[i] == 0){
            cout << "false ";
        }
        else{
            cout << "true ";
        }
    }
    return 0;
}