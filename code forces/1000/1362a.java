// Johnny has recently found an ancient, broken computer. The machine has only one register, which allows one to put in there one variable. Then in one operation, you can shift its bits left or right by at most three positions. The right shift is forbidden if it cuts off some ones. So, in fact, in one operation, you can multiply or divide your number by 2
// , 4
//  or 8
// , and division is only allowed if the number is divisible by the chosen divisor.

// Formally, if the register contains a positive integer x
// , in one operation it can be replaced by one of the following:

// x⋅2
// x⋅4
// x⋅8
// x/2
// , if x
//  is divisible by 2
// x/4
// , if x
//  is divisible by 4
// x/8
// , if x
//  is divisible by 8
// For example, if x=6
// , in one operation it can be replaced by 12
// , 24
// , 48
//  or 3
// . Value 6
//  isn't divisible by 4
//  or 8
// , so there're only four variants of replacement.

// Now Johnny wonders how many operations he needs to perform if he puts a
//  in the register and wants to get b
//  at the end.

// Input
// The input consists of multiple test cases. The first line contains an integer t
//  (1≤t≤1000
// ) — the number of test cases. The following t
//  lines contain a description of test cases.

// The first and only line in each test case contains integers a
//  and b
//  (1≤a,b≤1018
// ) — the initial and target value of the variable, respectively.

// Output
// Output t
//  lines, each line should contain one integer denoting the minimum number of operations Johnny needs to perform. If Johnny cannot get b
//  at the end, then write −1
// .

// Example
// InputCopy
// 10
// 10 5
// 11 44
// 17 21
// 1 1
// 96 3
// 2 128
// 1001 1100611139403776
// 1000000000000000000 1000000000000000000
// 7 1
// 10 8
// OutputCopy
// 1
// 1
// -1
// 0
// 2
// 2
// 14
// 0
// -1
// -1


import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      long a = sc.nextLong();
      long b = sc.nextLong();

      int setbits_a=0, setbits_b=0;
      long temp=a;
      while(temp!=0){
        temp=temp&(temp-1);
        setbits_a++;
      }
      temp=b;
      while(temp!=0){
        temp=temp&(temp-1);
        setbits_b++;
      }
      if(setbits_a!=setbits_b) System.out.println(-1);
      else{
        int count=0;
        if(a>b){
          while(a%8==0 && a/8>=b){
            a/=8;
            count++;
            
          }
          while(a%4==0 && a/4>=b){
            a/=4;
            count++;
          }
          while(a%2==0 && a/2>=b){
            a/=2;
            count++;
          }
        }
        else{
          while(b%8==0 && b/8>=a){
            b/=8;
            count++;
          }
          while(b%4==0 && b/4>=a){
            b/=4;
            count++;
          }
          while(b%2==0 && b/2>=a){
            b/=2;
            count++;
          }
        }
        if(a==b) System.out.println(count);
        else System.out.println(-1);
      }
    }
  }
}
