import java.util.Scanner;

public class natural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter num: ");
        int n = sc.nextInt();

        int i = 0;
        int sum =0;
        while(i<=n){
            sum+=i;
            i++;
        }
        System.out.println(sum);
    }
}
