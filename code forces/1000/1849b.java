// Monocarp is playing yet another computer game. And yet again, his character is killing some monsters. There are n
//  monsters, numbered from 1
//  to n
// , and the i
// -th of them has ai
//  health points initially.

// Monocarp's character has an ability that deals k
//  damage to the monster with the highest current health. If there are several of them, the one with the smaller index is chosen. If a monster's health becomes less than or equal to 0
//  after Monocarp uses his ability, then it dies.

// Monocarp uses his ability until all monsters die. Your task is to determine the order in which monsters will die.

// Input
// The first line contains a single integer t
//  (1≤t≤104
// ) — the number of test cases.

// The first line of each test case contains two integers n
//  and k
//  (1≤n≤3⋅105
// ; 1≤k≤109
// ) — the number of monsters and the damage which Monocarp's ability deals.

// The second line contains n
//  integers a1,a2,…,an
//  (1≤ai≤109
// ) — the initial health points of monsters.

// The sum of n
//  over all test cases doesn't exceed 3⋅105
// .

// Output
// For each test case, print n
//  integers — the indices of monsters in the order they die.

// Example
// InputCopy
// 3
// 3 2
// 1 2 3
// 2 3
// 1 1
// 4 3
// 2 8 3 5
// OutputCopy
// 2 1 3 
// 1 2 
// 3 1 2 4 


import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                int val=sc.nextInt();
                arr[i]=(val%k==0)? k: val%k;
            }
            ArrayList<int[]> a = new ArrayList<>();
            for(int i=0;i<n;i++) a.add(new int[]{i, arr[i]});
            
            Collections.sort(a,(x,y)->{
              if(x[1]!=y[1]) return y[1]-x[1];
              else{
                return x[0]-y[0];
              }
            });
            for(int i=0;i<n;i++) System.out.print(a.get(i)[0]+1+" ");
            System.out.println();
        }
    }
}
