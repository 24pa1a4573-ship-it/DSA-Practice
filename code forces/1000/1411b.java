// We call a positive integer number fair if it is divisible by each of its nonzero digits. For example, 102
//  is fair (because it is divisible by 1
//  and 2
// ), but 282
//  is not, because it isn't divisible by 8
// . Given a positive integer n
// . Find the minimum integer x
// , such that n≤x
//  and x
//  is fair.

// Input
// The first line contains number of test cases t
//  (1≤t≤103
// ). Each of the next t
//  lines contains an integer n
//  (1≤n≤1018
// ).

// Output
// For each of t
//  test cases print a single integer — the least fair number, which is not less than n
// .

// Example
// InputCopy
// 4
// 1
// 282
// 1234567890
// 1000000000000000000
// OutputCopy
// 1
// 288
// 1234568040
// 1000000000000000000


import java.util.*;
public class Main{
  public static boolean isFair(long n){
    long temp=n;
    while(temp>0){
      long val=temp%10;
      if(val!=0){
        if(n%val!=0) return false;
      }
      temp/=10;
    }
    return true;
  }
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      long n = sc.nextLong();
      long temp=n;
      boolean flag=true;
      while(flag){
        if(isFair(temp)) break;
        temp++;
      }
      System.out.println(temp);
    }
  }
}
