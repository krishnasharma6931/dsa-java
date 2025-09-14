public class SwapDigitsandPosition {
    public static void main(String[] args) {
        int num = 32145;
        System.out.println("number is " + num);
        int pos = 0;
        int sum = 0;
        while(num != 0){
        int digit = num % 10;
        pos++;
        int pow = (int) Math.pow(10, digit - 1);
        sum = sum + pos * pow;
        num = num /10;
        
        }
        System.out.println("Swapped Number is "  + sum);
    }
    
}
