import java.util.Scanner;

public class CountingOccurance {
    public static void main(String[] args) {
        //This is program to count the occuranec of a number//
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number:");
        int numb = input.nextInt();
        //i have to check the occurance of 5//
        int count = 0;
        while (numb > 0) {
            int rem = numb % 10;
            if(rem == 5){
                count++;
            }
            numb = numb / 10 ;
            
        }
        System.out.println(count);


    }
}
