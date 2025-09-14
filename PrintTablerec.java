public class PrintTablerec {
    static void printTable(int num,int i){
        if(i==0){
            return;
        }
        int mul = num*i;
        printTable(num,i-1);
        System.out.println(num+"*"+i+"="+mul);

    }
    static String printTable2(int num ,int i){
        if(i==11){
            //String r = new String();
            return "";
        }
        String r1 = printTable2(num, i+1);
        return num + "*" + i+ "=" + (num*i) + "\n" + r1;
    }
    public static void main(String[] args) {
        //printTable(5,10);
        String r = printTable2(5,1);
        System.out.println(r);
    }
}
