import com.npru.se.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner (System.in);
        IO.println("Input yourName");
        String name = input.nextLine();
        IO.println("Input your age");
        byte age = input.nextByte();
        boolean isVote = age >= 18;

        IO.println("Your Name is "+name+" and Age is "+age);

        if (isVote){
            IO.println(name.toUpperCase()+" You can Vote");
        }else {
            IO.println(name.toUpperCase()+" you can't vote");
        }

        /*
        int amountDfStudent = 20;
        double price = 25.50;
        String productName = "Mocha Coffee";

        System.out.printf ("Number of Student : %d %n",amountDfStudent);
        System.out.printf("Price is : %f \n",price);
        System.out.printf("%s : %.2f \n",productName,price);
    System.out.println("Hello Main");
    SubMain sub = new SubMain();
    SubMain.HelloSubMain();
    */
    }
}

