// Alice gave Bob two integers a
//  and b
//  (a>0
//  and b≥0
// ). Being a curious boy, Bob wrote down an array of non-negative integers with MEX
//  value of all elements equal to a
//  and XOR
//  value of all elements equal to b
// .

// What is the shortest possible length of the array Bob wrote?

// Recall that the MEX
//  (Minimum EXcluded) of an array is the minimum non-negative integer that does not belong to the array and the XOR
//  of an array is the bitwise XOR of all the elements of the array.

// Input
// The input consists of multiple test cases. The first line contains an integer t
//  (1≤t≤5⋅104
// ) — the number of test cases. The description of the test cases follows.

// The only line of each test case contains two integers a
//  and b
//  (1≤a≤3⋅105
// ; 0≤b≤3⋅105
// ) — the MEX
//  and XOR
//  of the array, respectively.

// Output
// For each test case, output one (positive) integer — the length of the shortest array with MEX
//  a
//  and XOR
//  b
// . We can show that such an array always exists.

// Example
// InputCopy
// 5
// 1 1
// 2 1
// 2 0
// 1 10000
// 2 10000
// OutputCopy
// 3
// 2
// 3
// 2
// 3

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int[] pre = new int[3*100000+1];
    for(int i=1;i<3*100000+1;i++) pre[i]=i^pre[i-1];
    int t = sc.nextInt();
    while(t-->0){
      int a  = sc.nextInt();
      int b = sc.nextInt();
      int xor=pre[a-1];
      if(xor==b) System.out.println(a);
      else if((xor^b)!=a) System.out.println(a+1);
      else System.out.println(a+2);
    }
  }
}
