// https://leetcode.com/problems/number-of-good-pairs/description/

#include<bits/stdc++.h>
using namespace std;

int numIdenticalPairs(vector<int> arr){
    unordered_map<int, int> map;
    int count = 0;
    for(int i = 0; i < arr.size(); i++){
        map[arr[i]]++;
        count += map[arr[i]] - 1;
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
    cout << "Result: " << numIdenticalPairs(arr);
    return 0;
}