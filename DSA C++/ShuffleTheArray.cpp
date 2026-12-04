// https://leetcode.com/problems/shuffle-the-array/

#include<bits/stdc++.h>
using namespace std;

vector<int> shuffle(vector<int> arr, int n){
      vector<int> nums(arr.size());
      for(int i = 0; i < n; i++){
            nums[2 * i] = arr[i];
            nums[2 * i + 1] = arr[i + n];
      }
      return nums;
}

int main(){
      int n;
      cout << "Enter the length of the array :- ";
      cin >> n;
      vector<int> arr(n * 2);
      cout << "Enter the elements of the array :- ";
      for(int i = 0; i < arr.size(); i++){
            cin >> arr[i];
      }
      vector<int> nums = shuffle(arr, n);
      cout << "Result: ";
      for(int num : nums){
            cout << num << " ";
      }
      return 0;
}