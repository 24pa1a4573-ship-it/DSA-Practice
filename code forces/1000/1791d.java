// Let's denote the f(x)
//  function for a string x
//  as the number of distinct characters that the string contains. For example f(abc)=3
// , f(bbbbb)=1
// , and f(babacaba)=3
// .

// Given a string s
// , split it into two non-empty strings a
//  and b
//  such that f(a)+f(b)
//  is the maximum possible. In other words, find the maximum possible value of f(a)+f(b)
//  such that a+b=s
//  (the concatenation of string a
//  and string b
//  is equal to string s
// ).

// Input
// The input consists of multiple test cases. The first line contains an integer t
//  (1≤t≤104
// ) — the number of test cases. The description of the test cases follows.

// The first line of each test case contains an integer n
//  (2≤n≤2⋅105
// ) — the length of the string s
// .

// The second line contains the string s
// , consisting of lowercase English letters.

// It is guaranteed that the sum of n
//  over all test cases does not exceed 2⋅105
// .

// Output
// For each test case, output a single integer  — the maximum possible value of f(a)+f(b)
//  such that a+b=s
// .

// Example
// InputCopy
// 5
// 2
// aa
// 7
// abcabcd
// 5
// aaaaa
// 10
// paiumoment
// 4
// aazz
// OutputCopy
// 2
// 7
// 2
// 10



import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            sc.nextLine();
            String s=sc.next();
            int[] arr = new int[26];
            HashMap<Character, Integer> map = new HashMap<>();
            for(char c: s.toCharArray()) map.put(c, map.getOrDefault(c,0)+1);
            int ans=Math.max(2,map.size()-1);
            HashSet<Character> set = new HashSet<>();
            for(char c: s.toCharArray()){
              if(map.get(c)==1){
                map.remove(c);
              }
              else map.put(c,map.get(c)-1);
              set.add(c);
              ans=Math.max(ans, map.size()+set.size());
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
