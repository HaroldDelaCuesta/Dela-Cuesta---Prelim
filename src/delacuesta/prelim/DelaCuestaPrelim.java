package delacuesta.prelim;

import java.util.Scanner;

public class DelaCuestaPrelim {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       float pre, mid;
       
        System.out.println("Enter Prelim score: ");
        pre = input.nextFloat();
        
        System.out.println("Enter Midterm score: ");
        mid = input.nextFloat();
        
        System.out.printf("Total average: %.2f",(pre + mid)/2);
        
    }
    
}
