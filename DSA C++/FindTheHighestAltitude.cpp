// https://leetcode.com/problems/find-the-highest-altitude/description/

#include<bits/stdc++.h>
using namespace std;

int largestAltitude(vector<int> arr){
    int sum = 0;
    int maxSum = 0;
    for(int i : arr){
        maxSum = max(maxSum, sum);
        sum += i;
    }
    maxSum = max(maxSum, sum);
    return maxSum;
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
    cout << "Result: " << largestAltitude(arr);
    return 0;
}