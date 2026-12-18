// You are given a bracket sequence s
//  of length n
// , where n
//  is even (divisible by two). The string s
//  consists of n2
//  opening brackets '(' and n2
//  closing brackets ')'.

// In one move, you can choose exactly one bracket and move it to the beginning of the string or to the end of the string (i.e. you choose some index i
// , remove the i
// -th character of s
//  and insert it before or after all remaining characters of s
// ).

// Your task is to find the minimum number of moves required to obtain regular bracket sequence from s
// . It can be proved that the answer always exists under the given constraints.

// Recall what the regular bracket sequence is:

// "()" is regular bracket sequence;
// if s
//  is regular bracket sequence then "(" + s
//  + ")" is regular bracket sequence;
// if s
//  and t
//  are regular bracket sequences then s
//  + t
//  is regular bracket sequence.
// For example, "()()", "(())()", "(())" and "()" are regular bracket sequences, but ")(", "()(" and ")))" are not.

// You have to answer t
//  independent test cases.

// Input
// The first line of the input contains one integer t
//  (1≤t≤2000
// ) — the number of test cases. Then t
//  test cases follow.

// The first line of the test case contains one integer n
//  (2≤n≤50
// ) — the length of s
// . It is guaranteed that n
//  is even. The second line of the test case containg the string s
//  consisting of n2
//  opening and n2
//  closing brackets.

// Output
// For each test case, print the answer — the minimum number of moves required to obtain regular bracket sequence from s
// . It can be proved that the answer always exists under the given constraints.

// Example
// InputCopy
// 4
// 2
// )(
// 4
// ()()
// 8
// ())()()(
// 10
// )))((((())
// OutputCopy
// 1
// 0
// 1
// 3


import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      sc.nextLine();
      String s = sc.nextLine();

      int count=0, misPlaced=0;
      for(int i=0;i<n;i++){
        if(s.charAt(i)=='(') count++;
        if(s.charAt(i)==')'){
          count--;
          if(count<0){
            misPlaced++;
            count=0;
          }
        }
      }
      misPlaced+=count;
      System.out.println(misPlaced/2);
    }
  }
}
