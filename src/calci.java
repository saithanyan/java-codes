import java.util.Scanner;

public class calci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a: ");
        int a = sc.nextInt();
        System.out.println("enter b: ");
        int b = sc.nextInt();
        int operator;
        System.out.println("Enter operator +,-,*,/ or % : ");
        operator = sc.next().charAt(0);

        switch (operator)
        {
            case '+' :
                System.out.println(a + "+" + b + "=" + (a+b));
                break;
            case '-' :
                System.out.println(a + "-" + b + "=" + (a+-b));
                break;
            case '*' :
                System.out.println(a + "*" + b + "=" + (a*b));
                break;
            case '/' :
                System.out.println(a + "/" + b + "=" + (a/b));
                break;
            case '%' :
                System.out.println(a + "%" + b + "=" + (a%b));
                break;



        }
    }
}
