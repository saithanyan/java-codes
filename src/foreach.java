public class foreach {
    public static void main(String[] args) {
       int[] a = {1,2,3,5,5};

       int sum=0;
       for(int b : a){
           sum += b;
       }
        System.out.println(sum);
    }
}
