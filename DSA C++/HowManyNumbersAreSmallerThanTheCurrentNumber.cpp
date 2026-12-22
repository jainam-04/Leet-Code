// https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/

#include<bits/stdc++.h>
using namespace std;

vector<int> smallerNumbersThanCurrent(vector<int> arr){
    vector<int> nums(arr.size());
    for(int i = 0; i < arr.size(); i++){
        int count = 0;
        for(int j = 0; j < arr.size(); j++){
            if((i != j) && (arr[j] < arr[i])){
                count++;
            }
        }
        nums[i] = count;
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
    vector<int> nums = smallerNumbersThanCurrent(arr);
    cout << "Result: ";
    for(int num : nums){
        cout << num << " ";
    }
    return 0;
}