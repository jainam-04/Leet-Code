// https://leetcode.com/problems/count-items-matching-a-rule/

#include<bits/stdc++.h>
using namespace std;

int countMatches(vector<vector<string>> items, string ruleKey, string ruleVaue){
    int count = 0;
    int rk;
    if(ruleKey == "type"){
        rk = 0;
    }
    else if(ruleKey == "color"){
        rk = 1;
    }
    else{
        rk = 2;
    }
    for(int i = 0; i < items.size(); i++){
        if(items[i][rk] == ruleVaue){
            count++;
        }
    }
    return count;
}

int main(){
    int rows;
    cout << "Enter the number of rows :- ";
    cin >> rows;
    int cols;
    cout << "Enter the number of columns :- ";
    cin >> cols;
    vector<vector<string>> list(rows, vector<string>(cols));
    for(int i = 0; i < rows; i++){
        cout << "Enter " << cols << " number of string :- ";
        for(int j = 0; j < cols; j++){
            cin >> list[i][j];
        }
    }
    string ruleKey;
    cout << "Enter the rule key :- ";
    cin >> ruleKey;
    string ruleValue;
    cout << "Enter the rule value :- ";
    cin >> ruleValue;
    cout << "Result: " << countMatches(list, ruleKey, ruleValue);
    return 0;
}