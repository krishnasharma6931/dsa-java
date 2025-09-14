public class GCD {
    public static void main(String[] args) {
        int num1 = 12;
        int num2=18;
        int smaller=num1<num2?num1:num2;
        int gcd=1;
        for(int i=1;i<=smaller;i++){
            if(num1%i==0 && num2%i==0){
                gcd=i;
            }
    System.out.println(gcd);

        }
    }
}
