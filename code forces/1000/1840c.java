// Dima Vatrushin is a math teacher at school. He was sent on vacation for n
//  days for his good work. Dima has long dreamed of going to a ski resort, so he wants to allocate several consecutive days and go skiing. Since the vacation requires careful preparation, he will only go for at least k
//  days.

// You are given an array a
//  containing the weather forecast at the resort. That is, on the i
// -th day, the temperature will be ai
//  degrees.

// Dima was born in Siberia, so he can go on vacation only if the temperature does not rise above q
//  degrees throughout the vacation.

// Unfortunately, Dima was so absorbed in abstract algebra that he forgot how to count. He asks you to help him and count the number of ways to choose vacation dates at the resort.

// Input
// The first line of the input contains an integer t
//  (1≤t≤104
// ) — the number of test cases.

// Then follow the descriptions of the test cases.

// The first line of each test case contains three integers n
// , k
// , q
//  (1≤n≤2⋅105
// , 1≤k≤n
// , −109≤q≤109
// ) — the length of the array a
// , the minimum number of days at the resort, and the maximum comfortable temperature for Dima.

// The second line of each test case contains n
//  integers a1,a2,a3,…,an
//  (−109≤ai≤109
// ) — the temperature at the ski resort.

// The sum of all n
//  values over all test cases does not exceed 2⋅105
// .

// Output
// Output t
//  integers, each of which is the answer to the corresponding test case — the number of ways for Dima to choose vacation dates at the resort.

// Example
// InputCopy
// 7
// 3 1 15
// -5 0 -10
// 5 3 -33
// 8 12 9 0 5
// 4 3 12
// 12 12 10 15
// 4 1 -5
// 0 -1 2 5
// 5 5 0
// 3 -1 4 -5 -3
// 1 1 5
// 5
// 6 1 3
// 0 3 -2 5 -4 -4
// OutputCopy
// 6
// 0
// 1
// 0
// 0
// 1
// 9



import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int q=sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++) arr[i]=sc.nextInt();
            long ans=0, count=0;
            for(int i=0;i<n;i++){
                while(i<n && arr[i]<=q){
                    i++;
                    count++;
                }
                if(count>=k){
                    count=count-k+1;
                    ans+=((count*(count+1))/2);
                }
                count=0;
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
