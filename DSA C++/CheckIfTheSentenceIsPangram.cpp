// https://leetcode.com/problems/check-if-the-sentence-is-pangram/description/

#include<bits/stdc++.h>
using namespace std;

bool checkIfPangram(string str){
    unordered_set<char> set;
    for(int i = 0; i < str.size(); i++){
        if(isalpha(str[i])){
            set.insert(str[i]);
        }
    }
    return set.size() == 26;
}

int main(){
    string str;
    cout << "Enter the string :- ";
    cin >> str;
    if(checkIfPangram(str)){
        cout << "Result: True";
    }
    else{
        cout << "Result: False";
    }
    return 0;
}