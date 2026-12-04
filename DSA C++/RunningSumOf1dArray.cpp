// https://leetcode.com/problems/running-sum-of-1d-array/

#include<bits/stdc++.h>
using namespace std;

vector<int> runningSum(vector<int> arr){
      int sum = 0;
      for(int i = 0; i < arr.size(); i++){
            sum += arr[i];
            arr[i] = sum;
      }
      return arr;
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
      vector<int> nums = runningSum(arr);
      cout << "Result: ";
      for(int num : nums){
            cout << num << " ";
      }
      return 0;
}