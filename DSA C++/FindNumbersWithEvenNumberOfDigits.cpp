// https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/

#include<bits/stdc++.h>
using namespace std;

int findNumbers(vector<int> nums){
    int count = 0;
    for(int num : nums){
        if((int) (log10(num) + 1) % 2 == 0){
            count++;
        }
    }
    return count;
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
    cout << "Result: " << findNumbers(arr);
    return 0;
}