public class extranumbersif {
    public static void main(String[] args) {
        int a = 2;
        int b = 2;
        int c = 3;
        if(a==b){
            System.out.println("Extra number is : "+ c);

        }
        else if(b==c){
            System.out.println("Extra number is : "+ a);
        }
        else if(c==a){
            System.out.println("Extra number is : "+ b);
        }
        else{
            System.out.println("invalid");
        }
    }
}
