// https://leetcode.com/problems/build-array-from-permutation/

#include<bits/stdc++.h>
using namespace std;

vector<int> buildArray(vector<int> arr){
      vector<int> nums(arr.size());
      for(int i = 0; i < nums.size(); i++){
            nums[i] = arr[arr[i]];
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
      vector<int> nums = buildArray(arr);
      cout << "Result: ";
      for(int num : nums){
            cout << num << " ";
      }
      return 0;
}