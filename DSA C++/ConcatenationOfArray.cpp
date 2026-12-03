// https://leetcode.com/problems/concatenation-of-array/

#include<bits/stdc++.h>
using namespace std;

vector<int> getConcatenation(vector<int> arr){
      vector<int> nums(arr.size() * 2);
      for(int i = 0; i < nums.size(); i++){
            nums[i] = arr[i % arr.size()];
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
      vector<int> nums = getConcatenation(arr);
      cout << "Result: ";
      for(int num : nums){
            cout << num << " ";
      }
      return 0;
}