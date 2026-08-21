
import java.util.Scanner;

class q1b{
    
    public static void main(String[] args) {
        //creating a new scanner object to store the input 
        Scanner UserInput = new Scanner(System.in);
        System.out.print("Enter the length(In Feet): ");
        double feet = UserInput.nextDouble();
        double Meters = feet * 0.305;
        System.out.println("the Feet " + feet +" in Meters is: " + Meters );

    }

}