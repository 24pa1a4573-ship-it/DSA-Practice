// Positive integer x
//  is called divisor of positive integer y
// , if y
//  is divisible by x
//  without remainder. For example, 1
//  is a divisor of 7
//  and 3
//  is not divisor of 8
// .

// We gave you an integer d
//  and asked you to find the smallest positive integer a
// , such that

// a
//  has at least 4
//  divisors;
// difference between any two divisors of a
//  is at least d
// .
// Input
// The first line contains a single integer t
//  (1≤t≤3000
// ) — the number of test cases.

// The first line of each test case contains a single integer d
//  (1≤d≤10000
// ).

// Output
// For each test case print one integer a
//  — the answer for this test case.

// Example
// InputCopy
// 2
// 1
// 2
// OutputCopy
// 6
// 15

import java.util.*;
public class Main{
  public static long helper(long n){
    for(long i=n;;i++){
      boolean flag=true;
      for(long j=2;j*j<=i;j++){
        if(i%j==0){
          flag=false;
          break;
        }
      }
      if(flag) return i;
    }
  }
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int d = sc.nextInt();

      long p = helper(d+1);
      long q = helper(p+d);

      long ans = Math.min(1L*p*p*p, 1L*p*q);
      System.out.println(ans);

      
    }
    sc.close();
  }
}
// 15
