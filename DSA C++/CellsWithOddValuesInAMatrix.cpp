// https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/description/

#include<bits/stdc++.h>
using namespace std;

int oddCells(int m, int n, vector<vector<int>> indices){
    int count = 0;
    vector<int> rows(m);
    vector<int> cols(n);
    for(vector<int> index : indices){
        rows[index[0]]++;
        cols[index[1]]++;
    }
    for(int k = 0; k < m * n; k++){
        int i = k / n;
        int j = k % n;
        if((rows[i] + cols[j]) % 2 != 0){
            count++;
        }
    }
    return count;
}

int main(){
    int m;
    cout << "Enter the number of rows :- ";
    cin >> m;
    int n;
    cout << "Enter the number of columns :- ";
    cin >> n;
    int rows;
    cout << "Enter the number of rows for indices matrix :- ";
    cin >> rows;
    int cols;
    cout << "Enter the number of columsn for indices matrix :- ";
    cin >> cols;
    vector<vector<int>> arr(rows, vector<int>(cols));
    for(int i = 0; i < rows; i++){
        cout << "Enter the indices :- ";
        for(int j = 0; j < cols; j++){
            cin >> arr[i][j];
        }
    }
    cout << "Result: " << oddCells(m, n, arr);
    return 0;
}