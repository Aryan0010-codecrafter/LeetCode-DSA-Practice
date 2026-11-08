import java.util.*;
public class factorial{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fact = 1;
        while(num > 0){
            fact = fact * num;
            num = num - 1;
            

        }System.out.println("factorial of given number is  " + fact);
    }
}