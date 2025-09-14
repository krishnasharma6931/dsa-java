public class Pattern {
    /*static void pattern1(){
        int n =5;
        for(int row=1;row<=n; row++){
            for(int col = 1; col<=row; col++){
                System.out.print("*");
            }
            System.out.println();
        }*/
        /*static void pattern2(){
            int n = 5;
        for(int row=1;row<=n; row--){
            for(int col = 1; col<=row; col--){
                System.out.print("*");
            }
            System.out.println();
        }
        }
    }*/
        static void pattern3(){
            int n=5;
            for(int row=1;row<=n;row++){
                for(int space=1; space<=n-row; space++){
                    System.out.println(" ");
                }

            }

        }
    public static void main(String[] args) {
        //pattern1();
    }
}
