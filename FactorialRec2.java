public class FactorialRec2 {
    static int fact(int num){
        if(num==1){
            return 1;
        }
        int smallresult = fact(num-1);
        return smallresult*num;
    }

    static void fact(int num,int r){
       /*if(num==1){
            System.out.println(result);
            return;
        }
        fact(num-1,result*num);*/
   // result=num*fact;
    }
    public static void main(String[] args) {
        int r =fact(5);
        System.out.println(r);
        //fact(5,1); 
    }
}
