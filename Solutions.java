//1. Enter 3 numbers from the user & make a function to print their average.
// import java.util.*;
// public class Solutions { 
//    public static void main(String args[]) { 
//       Scanner sc = new Scanner(System.in); 
//       int a = sc.nextInt(); 
//       int b = sc.nextInt(); 
//       int c = sc.nextInt(); 
 
//       int average = (a + b + c) / 3; 
//       System.out.println(average); 
//    }    
// } 


// // 2. Write a function to print the sum of all odd numbers from 1 to n. 
// import java.util.*; 
 
// public class Solutions { 
//    public static void printSum(int n) { 
//        int sum = 0; 
 
//       for(int i=1; i<=n; i++) { 
//         if(i % 2 != 0) { 
//             sum = sum + i; 
//         } 
//       } 
 
//       System.out.println(sum); 
//    } 
//    public static void main(String args[]) { 
//       Scanner sc = new Scanner(System.in);
//             int n = sc.nextInt(); 
//       printSum(n); 
//    }    
// } 

// 3. Write a function which takes in 2 numbers and returns the greater of those 
// two. 
import java.util.*; 
 
public class Solutions { 
   public static int getGreater(int a, int b) { 
      if(a > b) { 
          return a; 
      } else { 
          return b; 
      } 
   } 
   public static void main(String args[]) { 
      Scanner sc = new Scanner(System.in); 
      int a = sc.nextInt(); 
      int b = sc.nextInt(); 
      System.out.println(getGreater(a, b)); 
   }  
}

