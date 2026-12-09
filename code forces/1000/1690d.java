// You have a stripe of checkered paper of length n
// . Each cell is either white or black.

// What is the minimum number of cells that must be recolored from white to black in order to have a segment of k
//  consecutive black cells on the stripe?

// If the input data is such that a segment of k
//  consecutive black cells already exists, then print 0.

// Input
// The first line contains an integer t
//  (1≤t≤104
// ) — the number of test cases.

// Next, descriptions of t
//  test cases follow.

// The first line of the input contains two integers n
//  and k
//  (1≤k≤n≤2⋅105
// ). The second line consists of the letters 'W' (white) and 'B' (black). The line length is n
// .

// It is guaranteed that the sum of values n
//  does not exceed 2⋅105
// .

// Output
// For each of t
//  test cases print an integer — the minimum number of cells that need to be repainted from white to black in order to have a segment of k
//  consecutive black cells.

// Example
// InputCopy
// 4
// 5 3
// BBWBW
// 5 5
// BBWBW
// 5 1
// BBWBW
// 1 1
// W
// OutputCopy
// 1
// 2
// 0

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      int k=sc.nextInt();
      sc.nextLine();
      String s = sc.next();
      int ans=Integer.MAX_VALUE, count=0;
      for(int i=0;i<k;i++){
        if(s.charAt(i)=='W') count++;
      }
      ans=Math.min(ans,count);
      for(int i=k;i<n;i++){
        if(s.charAt(i)=='W') count++;
        if(s.charAt(i-k)=='W') count--;
        ans=Math.min(count,ans);
      }
      System.out.println(ans);

    }
  }
}
// 1
