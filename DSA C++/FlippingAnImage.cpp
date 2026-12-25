// https://leetcode.com/problems/flipping-an-image/

#include<bits/stdc++.h>
using namespace std;

vector<vector<int>> flipAndInvertImage(vector<vector<int>> image){
    for(int i = 0; i < image.size(); i++){
        int start = 0;
        int end = image[i].size() - 1;
        while(start <= end){
            int temp = image[i][start];
            image[i][start] = image[i][end];
            image[i][end] = temp;
            start++;
            end--;
        }
        for(int j = 0; j < image[i].size(); j++){
            if(image[i][j] == 0){
                image[i][j] = 1;
            }
            else{
                image[i][j] = 0;
            }
        }
    }
    return image;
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
    vector<vector<int>> nums = flipAndInvertImage(arr);
    cout << "Result: " << endl;
    for(vector<int> num : nums){
        for(int n : num){
            cout << n << " ";
        }
        cout << endl;
    }
    return 0;
}