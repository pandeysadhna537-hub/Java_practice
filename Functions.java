import java.util.*;
// public class firstclass {
//     public static void main(String[] args) {
//         //primitive
//         // byte age = 30;
//         // int phone = 1234567890;
//         // long phone2 = 12345678900L;
//         // float pi = 3.14F;
//         // char letter = '@';
//         // boolean isAdult = false;
//         int num1 = 4;
//         int num2 = 5;
//         int num3 = 6;
//         int result = num1+num2+num3;
//         System.out.println(result);
        

//     }
// }

// public class Solutions {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
        
//         int average = (a + b + c)/3;
//         System.out.println(average);
//     }

// }
public class Functions {
    public static void calculateSum(int n){
        int sum = 0;
        
    for(int i = 1; i<=n; i++){
        if(i%2 != 0){
            sum = sum+i;
        }
    }    
    System.out.println(sum);
        
}
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    calculateSum(n);
    
  }
    
}