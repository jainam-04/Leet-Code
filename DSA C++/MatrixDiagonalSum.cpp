// https://leetcode.com/problems/matrix-diagonal-sum/description/

#include<bits/stdc++.h>
using namespace std;

int diagonalSum(vector<vector<int>> mat){
    int sum = 0;
    int diagonal1 = 0;
    int diagonal2 = 0;
    for(int i = 0, j = 0; i < mat.size(); i++, j++){
        diagonal1 += mat[i][j];
    }
    for(int i = 0, j = mat.size() - 1; i < mat.size(); i++, j--){
        diagonal2 += mat[i][j];
    }
    sum = diagonal1 + diagonal2;
    if(mat.size() % 2 != 0){
        return sum - mat[mat.size() / 2][mat.size() / 2];
    }
    else{
        return sum;
    }
}

int main(){
    int rows;
    cout << "Enter the number of rows :- ";
    cin >> rows;
    int cols;
    cout << "Enter the number of columns :- ";
    cin >> cols;
    vector<vector<int>> arr(rows, vector<int>(cols));
    for(int i = 0; i < rows; i++){
        cout << "Enter " << cols << " elements in the array :- ";
        for(int j = 0; j < cols; j++){
            cin >> arr[i][j];
        }
    }
    cout << "Result: " << diagonalSum(arr);
    return 0;
}