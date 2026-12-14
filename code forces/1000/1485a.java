// You have two positive integers a
//  and b
// .

// You can perform two kinds of operations:

// a=⌊ab⌋
//  (replace a
//  with the integer part of the division between a
//  and b
// )
// b=b+1
//  (increase b
//  by 1
// )
// Find the minimum number of operations required to make a=0
// .

// Input
// The first line contains a single integer t
//  (1≤t≤100
// ) — the number of test cases.

// The only line of the description of each test case contains two integers a
// , b
//  (1≤a,b≤109
// ).

// Output
// For each test case, print a single integer: the minimum number of operations required to make a=0
// .

// Example
// InputCopy
// 6
// 9 2
// 1337 1
// 1 1
// 50000000 4
// 991026972 997
// 1234 5678
// OutputCopy
// 4
// 9
// 2
// 12
// 3

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int a = sc.nextInt();
      int b = sc.nextInt();
      int ans=Integer.MAX_VALUE;
      for(int i=0;i<32;i++){
        int add=i;
        int new_b=b+add, new_a=a;
        if(new_b==1) continue;
        while(new_a>0){
          new_a/=new_b;
          add++;
        }
        ans=Math.min(ans,add);
      }
      System.out.println(ans);
    }
    sc.close();
  }
}
// 1
