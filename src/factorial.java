import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num: ");
        int n = sc.nextInt();

        int i = 1;
        int mul =1;
        while(i<=n){
            mul*=i;
            i++;
        }
        System.out.println("The factorial of n is : " + mul);
    }
}
