import java.util.*;
public class calculator {
    public static void main (String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a ");
        int a= sc.nextInt();
        System.out.println("enter the value of b ");
        int b = sc.nextInt();
        System.out.println("enter the operator ");
        char operator = sc.next().charAt(0);
        float result = 0;

        switch(operator){
            case '+' : 
                result = a + b;
                System.out.println("Result: " + result);
                break;
                case '-' : 
                result = a - b;
                System.out.println("Result: " + result);
                break;
                case '*' : 
                result = a * b;
                System.out.println("Result: " + result);
                break;
                case '/' : 
                result= a / b;
                System.out.println("Result: " + result); 
        }
    }
}