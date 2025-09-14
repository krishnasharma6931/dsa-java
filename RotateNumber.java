public class RotateNumber {
    public static void main(String[] args) {
        /*int num = 12345;
        int copy = num;
        int sum = 0;
        int last = num % 10;
        int rnum = num / 10;
        int first = last*10000;
        sum = first + num;
        System.out.println(sum);*/
        int num = 12345;
        int copy = num;
        int k = 2;
        int count = 0;
        while(num>=10){
            count++;
            num = num /10;

        }
        num = copy;
        for(int i=0;i<=k;i++){
        int LastDigit = num % 10;
        num = LastDigit * (int) Math.pow(10,count) + num/10;}
        System.out.println(count);
        System.out.println(num);

    }
}
