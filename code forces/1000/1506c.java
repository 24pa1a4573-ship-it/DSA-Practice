// You are given the strings a
//  and b
// , consisting of lowercase Latin letters. You can do any number of the following operations in any order:

// if |a|>0
//  (the length of the string a
//  is greater than zero), delete the first character of the string a
// , that is, replace a
//  with a2a3…an
// ;
// if |a|>0
// , delete the last character of the string a
// , that is, replace a
//  with a1a2…an−1
// ;
// if |b|>0
//  (the length of the string b
//  is greater than zero), delete the first character of the string b
// , that is, replace b
//  with b2b3…bn
// ;
// if |b|>0
// , delete the last character of the string b
// , that is, replace b
//  with b1b2…bn−1
// .
// Note that after each of the operations, the string a
//  or b
//  may become empty.

// For example, if a=
// "hello" and b=
// "icpc", then you can apply the following sequence of operations:

// delete the first character of the string a
//  ⇒
//  a=
// "ello" and b=
// "icpc";
// delete the first character of the string b
//  ⇒
//  a=
// "ello" and b=
// "cpc";
// delete the first character of the string b
//  ⇒
//  a=
// "ello" and b=
// "pc";
// delete the last character of the string a
//  ⇒
//  a=
// "ell" and b=
// "pc";
// delete the last character of the string b
//  ⇒
//  a=
// "ell" and b=
// "p".
// For the given strings a
//  and b
// , find the minimum number of operations for which you can make the strings a
//  and b
//  equal. Note that empty strings are also equal.

// Input
// The first line contains a single integer t
//  (1≤t≤100
// ). Then t
//  test cases follow.

// The first line of each test case contains the string a
//  (1≤|a|≤20
// ), consisting of lowercase Latin letters.

// The second line of each test case contains the string b
//  (1≤|b|≤20
// ), consisting of lowercase Latin letters.

// Output
// For each test case, output the minimum number of operations that can make the strings a
//  and b
//  equal.

// Example
// InputCopy
// 5
// a
// a
// abcd
// bc
// hello
// codeforces
// hello
// helo
// dhjakjsnasjhfksafasd
// adjsnasjhfksvdafdser
// OutputCopy
// 0
// 2
// 13
// 3

import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    while(t-->0){
      String a = sc.next();
      String b = sc.next();
      int ans=0;
      for(int len=1;len<=Math.min(a.length(),b.length());len++){
        for(int i=0;i+len<=a.length();i++){
          for(int j=0;j+len<=b.length();j++){
            if(a.substring(i,i+len).equals(b.substring(j,j+len))){
              ans=Math.max(ans,len);
            }
          }
        }
      }
      System.out.println(a.length()+b.length()-2*ans);

    }
  }
}
// 20
