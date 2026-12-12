// A rectangle with its opposite corners in (0,0)
//  and (w,h)
//  and sides parallel to the axes is drawn on a plane.

// You are given a list of lattice points such that each point lies on a side of a rectangle but not in its corner. Also, there are at least two points on every side of a rectangle.

// Your task is to choose three points in such a way that:

// exactly two of them belong to the same side of a rectangle;
// the area of a triangle formed by them is maximum possible.
// Print the doubled area of this triangle. It can be shown that the doubled area of any triangle formed by lattice points is always an integer.

// Input
// The first line contains a single integer t
//  (1≤t≤104
// ) — the number of testcases.

// The first line of each testcase contains two integers w
//  and h
//  (3≤w,h≤106
// ) — the coordinates of the corner of a rectangle.

// The next two lines contain the description of the points on two horizontal sides. First, an integer k
//  (2≤k≤2⋅105
// ) — the number of points. Then, k
//  integers x1<x2<⋯<xk
//  (0<xi<w
// ) — the x
//  coordinates of the points in the ascending order. The y
//  coordinate for the first line is 0
//  and for the second line is h
// .

// The next two lines contain the description of the points on two vertical sides. First, an integer k
//  (2≤k≤2⋅105
// ) — the number of points. Then, k
//  integers y1<y2<⋯<yk
//  (0<yi<h
// ) — the y
//  coordinates of the points in the ascending order. The x
//  coordinate for the first line is 0
//  and for the second line is w
// .

// The total number of points on all sides in all testcases doesn't exceed 2⋅105
// .

// Output
// For each testcase print a single integer — the doubled maximum area of a triangle formed by such three points that exactly two of them belong to the same side.

// Example
// InputCopy
// 3
// 5 8
// 2 1 2
// 3 2 3 4
// 3 1 4 6
// 2 4 5
// 10 7
// 2 3 9
// 2 1 7
// 3 1 3 4
// 3 4 5 6
// 11 5
// 3 1 6 8
// 3 3 6 8
// 3 1 3 4
// 2 2 4
// OutputCopy
// 25
// 42


import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      long w=sc.nextInt();
      long h=sc.nextInt();
      int base_x=Integer.MIN_VALUE, base_y=Integer.MIN_VALUE;
      for(int i=0;i<4;i++){
        int val=sc.nextInt();
        int min=Integer.MAX_VALUE, max=Integer.MIN_VALUE;
        for(int j=0;j<val;j++){
          int temp=sc.nextInt();
          if(temp<min) min=temp;
          if(temp>max) max=temp;
        }
        if(i<2){
          base_x=Math.max(base_x, max-min);
        }
        if(i>1){
          base_y=Math.max(base_y, max-min);
        }
      }
      long ans=Math.max((long)base_x*h, (long)base_y*w);
      System.out.println(ans);
    }
  }
}
// 35
