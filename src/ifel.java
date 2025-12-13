import java.util.Scanner;

public class ifel {
    public static void main(String[] args) {
        int num ;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num  : ");
        num = sc.nextInt();
        if(num > 0){
            System.out.println(num + " is true");
        }
        else if (num==0) {
            System.out.println(num + "It is nuetral");
        }

        else{
            System.out.println(num + "false");
        }
    }
}
