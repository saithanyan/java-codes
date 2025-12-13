import java.util.Scanner;

public class ifprog {
    public static void main(String[] args) {
        int exp,thers,reward;

        Scanner sc = new Scanner(System.in);
        System.out.println("enter exp : ");
        exp = sc.nextInt();
        System.out.println("enter thers : ");
        thers = sc.nextInt();
        System.out.println("enter reward : ");
        reward = sc.nextInt();
        if(exp + reward >= thers){
            System.out.println("Move next level !!");
        }
        else {
            System.out.println("Stay there !");
        }

    }
}
