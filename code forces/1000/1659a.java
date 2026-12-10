// Team Red and Team Blue competed in a competitive FPS. Their match was streamed around the world. They played a series of n
//  matches.

// In the end, it turned out Team Red won r
//  times and Team Blue won b
//  times. Team Blue was less skilled than Team Red, so b
//  was strictly less than r
// .

// You missed the stream since you overslept, but you think that the match must have been neck and neck since so many people watched it. So you imagine a string of length n
//  where the i
// -th character denotes who won the i
// -th match  — it is R if Team Red won or B if Team Blue won. You imagine the string was such that the maximum number of times a team won in a row was as small as possible. For example, in the series of matches RBBRRRB, Team Red won 3
//  times in a row, which is the maximum.

// You must find a string satisfying the above conditions. If there are multiple answers, print any.

// Input
// The first line contains a single integer t
//  (1≤t≤1000
// )  — the number of test cases.

// Each test case has a single line containing three integers n
// , r
// , and b
//  (3≤n≤100
// ; 1≤b<r≤n
// , r+b=n
// ).

// Output
// For each test case, output a single line containing a string satisfying the given conditions. If there are multiple answers, print any.

// Examples
// InputCopy
// 3
// 7 4 3
// 6 5 1
// 19 13 6
// OutputCopy
// RBRBRBR
// RRRBRR
// RRBRRBRRBRRBRRBRRBR
// InputCopy
// 6
// 3 2 1
// 10 6 4
// 11 6 5
// 10 9 1
// 10 8 2
// 11 9 2
// OutputCopy
// RBR
// RRBRBRBRBR
// RBRBRBRBRBR
// RRRRRBRRRR
// RRRBRRRBRR

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      int r=sc.nextInt();
      int b=sc.nextInt();
      int maxLen=r/(b+1);
      int extras=r%(b+1);
      StringBuilder sb = new StringBuilder();
      for(int i=0;i<b+1;i++){
        int count=maxLen;
        while(count-->0) sb.append('R');
        if(extras-->0) sb.append('R');
        if(i<b) sb.append('B');
      }
      System.out.println(sb.toString());
    }
  }
}
// RRRBRRRBRRR
