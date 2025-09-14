public class Perfectmunber {
    public static void main(String[] args) {
        int num = 6;
        int i =1;
        int sum = 0;
        for(i=1;i<=num/2;i++){
            if(num%i==0){
                sum = sum+i;
                //System.out.println(sum);
            }
    
            }
            if(num==sum){
                System.out.println("Number is perfect");
    }else{
                System.out.println("Not a perfect number");
        }
    }
}
