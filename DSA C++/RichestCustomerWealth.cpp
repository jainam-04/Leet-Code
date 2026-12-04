// https://leetcode.com/problems/richest-customer-wealth/

#include<bits/stdc++.h>
using namespace std;

int maximumWealth(vector<vector<int>> arr){
      int maxSum = 0;
      for(int i = 0; i < arr.size(); i++){
            int sum = 0;
            for(int j = 0; j < arr[i].size(); j++){
                  sum += arr[i][j];
            }
            maxSum = max(maxSum, sum);
      }
      return maxSum;
}

int main(){
      int rows;
      cout << "Enter the number of rows :- ";
      cin >> rows;
      int cols;
      cout << "Enter the number of columns :- ";
      cin >> cols;
      vector<vector<int>> arr(rows, vector<int> (cols));
      for(int i = 0; i < rows; i++){
            cout << "Enter " << cols << " elements in the array :- ";
            for(int j = 0; j < cols; j++){
                  cin >> arr[i][j];
            }
      }
      cout << "Result: " << maximumWealth(arr) << endl;
      return 0;
}