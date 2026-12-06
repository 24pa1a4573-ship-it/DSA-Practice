// Stanley defines the beauty of an array a
//  of length n
// , which contains non-negative integers, as follows:
// ∑i=1n⌊aik⌋,
// which means that we divide each element by k
// , round it down, and sum up the resulting values.

// Stanley told Sam the integer k
//  and asked him to find an array a
//  of n
//  non-negative integers, such that the beauty is equal to b
//  and the sum of elements is equal to s
// . Help Sam — find any of the arrays satisfying the conditions above.

// Input
// Each test contains multiple test cases. The first line contains the number of test cases t
//  (1≤t≤1000
// ). Description of the test cases follows.

// The first line of each test case contains integers n
// , k
// , b
// , s
//  (1≤n≤105
// , 1≤k≤109
// , 0≤b≤109
// , 0≤s≤1018
// ).

// It is guaranteed that the sum of n
//  over all test cases does not exceed 105
// .

// Output
// For each test case print −1
//  if such array a
//  does not exist. Otherwise print n
//  non-negative integers a1,a2,…,an
//  (0≤ai≤1018
// ) — the answer.

// Example
// InputCopy
// 8
// 1 6 3 100
// 3 6 3 12
// 3 6 3 19
// 5 4 7 38
// 5 4 7 80
// 99978 1000000000 100000000 1000000000000000000
// 1 1 0 0
// 4 1000000000 1000000000 1000000000000000000
// OutputCopy
// -1
// -1
// 0 0 19
// 0 3 3 3 29
// -1
// -1
// 0

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      long n=sc.nextInt();
      long k=sc.nextInt();
      long b =sc.nextLong();
      long s = sc.nextLong();

      long min=k*b;
      long max=k*b+n*(k-1);

      if(s>=min && s<=max){
        long[] arr = new long[(int)n];
        long totalSum=k*b;
        arr[0]=k*b;
        for(int i=0;i<n;i++){
          long add=Math.min(k-1, s-totalSum);
          arr[i]+=add;
          totalSum+=add;
        }
        for(int i=0;i<n;i++) System.out.print(arr[i]+" ");
        System.out.println();
      }
      else System.out.println(-1);

    }
    sc.close();
    
    
  }
}
// 0 0 0 1000000000000000000
