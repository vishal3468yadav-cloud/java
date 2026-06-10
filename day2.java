// public class day2{
//     public static void main(String[]args){
//         System.out.println("hello world");
//     }
// }

// public class day2{
//     public static void main(String[]args){
//         int  a = 49;
//         int b = 7;
//         int sum = a + b ;
//         System.out.println("sum" + sum);
//     }
// }

// swap two number

// public class day2{
//     public static void main(String[]args){
//         int a = 10;
//         int b = 20;
//         int temp = a;
//          a = b;
//          b = temp;
//          System.out.println(a);
//          System.out.println(b);
//     }
// }

//check even or odd
// public class day2{
//     public static void main (String[]args){
//         int num = 20;
//         if(num% 2== 0){
//             System.out.println("even");

//         }else{
//             System.out.println("odd");
//         }
//     }
// }

// find largest of two numbers
// public class day2 {
//     public static void main (String[]args){
//         int a = 45;
//         int b = 60;
//         if( a > b){
//             System.out.println( a);


//         }else{
//             System.out.println( b);
//         }
//     }
// }

// user input question
// import java.util.Scanner;
// public class day2{
//     public static void main(String[]args){
//         Scanner sc = new Scanner (System.in);
//         System.out.println("enter a number");
//         int num = sc.nextInt();
//         System.out.println("you entered" + num);
//     }
// }

// import java.util.Scanner;
// public class day2{
//     public static void main(String[]args){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a first number");
//         int a = sc.nextInt();
//         System.out.println("enter s second number");
//         int b = sc.nextInt();
//         System.out.println("sum" + (a+b));
//     }
// }

import java.util.Scanner;
public class day2{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enetr a first number");
        int a = sc.nextInt();
        System.out.println("enter a second number");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("sum =" + sum);
        sc.close();
    }
}