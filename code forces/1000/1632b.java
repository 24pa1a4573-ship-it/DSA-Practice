// It  has finally been decided to build a roof over the football field in School 179. Its construction will require placing n
//  consecutive vertical pillars. Furthermore, the headmaster wants the heights of all the pillars to form a permutation p
//  of integers from 0
//  to n−1
// , where pi
//  is the height of the i
// -th pillar from the left (1≤i≤n)
// .

// As the chief, you know that the cost of construction of consecutive pillars is equal to the maximum value of the bitwise XOR of heights of all pairs of adjacent pillars. In other words, the cost of construction is equal to max1≤i≤n−1pi⊕pi+1
// , where ⊕
//  denotes the bitwise XOR operation.

// Find any sequence of pillar heights p
//  of length n
//  with the smallest construction cost.

// In this problem, a permutation is an array consisting of n
//  distinct integers from 0
//  to n−1
//  in arbitrary order. For example, [2,3,1,0,4]
//  is a permutation, but [1,0,1]
//  is not a permutation (1
//  appears twice in the array) and [1,0,3]
//  is also not a permutation (n=3
// , but 3
//  is in the array).

// Input
// Each test contains multiple test cases. The first line contains the number of test cases t
//  (1≤t≤104
// ). Description of the test cases follows.

// The only line for each test case contains a single integer n
//  (2≤n≤2⋅105
// ) — the number of pillars for the construction of the roof.

// It is guaranteed that the sum of n
//  over all test cases does not exceed 2⋅105
// .

// Output
// For each test case print n
//  integers p1
// , p2
// , …
// , pn
//  — the sequence of pillar heights with the smallest construction cost.

// If there are multiple answers, print any of them.

// Example
// InputCopy
// 4
// 2
// 3
// 5
// 10
// OutputCopy
// 0 1
// 2 0 1
// 3 2 1 0 4

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      n--;
      int bitPos=(int)Math.floor(Math.log(n)/Math.log(2));
      int bitVal=(int)Math.pow(2,bitPos);
      for(int i=bitVal-1;i>=0;i--) System.out.print(i+" ");
      for(int i=bitVal;i<=n;i++) System.out.print(i+" ");
      System.out.println();
    }
  }
}
// 4 6 3 2 0 8 9 1 7 5
