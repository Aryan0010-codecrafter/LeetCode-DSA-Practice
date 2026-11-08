import java.util.*;
public class reverseofnumber{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int lastdigit = 0;
        while(num>0){
            lastdigit= num % 10;
            System.out.print(lastdigit + " ");
            num = num / 10;

        }
        

    }
}