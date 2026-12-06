// You are given an integer n
// .

// Your task is to find two positive (greater than 0
// ) integers a
//  and b
//  such that a+b=n
//  and the least common multiple (LCM) of a
//  and b
//  is the minimum among all possible values of a
//  and b
// . If there are multiple answers, you can print any of them.

// Input
// The first line contains a single integer t
//  (1≤t≤100
// ) — the number of test cases.

// The first line of each test case contains a single integer n
//  (2≤n≤109
// ).

// Output
// For each test case, print two positive integers a
//  and b
//  — the answer to the problem. If there are multiple answers, you can print any of them.

// Example
// InputCopy
// 4
// 2
// 9
// 5
// 10
// OutputCopy
// 1 1
// 3 6
// 1 4

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      int a=1, b=n-1;
      for(int i=2;i*i<=n;i++){
        if(n%i==0){
          a=n/i;
          b=n-a;
          break;
        }
      }
      System.out.println(a+" "+b);
    }
  }
}
// 5 5
