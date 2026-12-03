// https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/

#include<bits/stdc++.h>
using namespace std;

int subtractProductAndSum(int num){
      int sum = 0;
      int product = 1;
      while(num > 0){
            int rem = num % 10;
            sum += rem;
            product *= rem;
            num /= 10;
      }
      return product - sum;
}

int main(){
      int num;
      cout << "Enter the number: ";
      cin >> num;
      cout << "Result: " << subtractProductAndSum(num) << endl;
      return 0;
}