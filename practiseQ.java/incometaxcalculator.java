import java.util.*;
public class incometaxcalculator {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();
        int tax;
        if(income < 500000){
            System.out.println("No Tax ");

        }
        else if(income >= 500000 && income < 1000000){
            tax = (int)(income * (0.2));
            System.out.println("Tax : " + tax);
        }
        else{
            tax = (int) (income * (0.3));
            System.out.println("Tax : " + tax);
        }
    }
}