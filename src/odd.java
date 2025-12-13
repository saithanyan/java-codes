import java.util.Scanner;

public class odd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = sc.nextInt();

        for(int i =1 ; i<=n ; i++)
        {
            System.out.println("The no.s are: " +(2*i-1));

        }
    }
}
