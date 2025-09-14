public class CountEvenandOddrec {
    static void countEvenOdd(int n,int even,int odd){
        if(n==0){
            System.out.println(even +"odd is" +odd);
            return;
        }
        if(n%2==0){
            even++;
        }
        else{
            odd++;
        }
        countEvenOdd(n-1,even,odd);
    }
    static int[] countEvenOdd(int n){
        if(n==0){
            int arr[]=new int[2];
            return arr;
        }
            int arr[] = countEvenOdd(n-1);
        if(n%2==0){
            arr[0]++;
        }
        else{
            arr[1]++;
        }
        return arr;
        
    }

    public static void main(String[] args) {
    int [] arrx = countEvenOdd(100);
    System.out.println(arrx[0]);
    System.out.println(arrx[1]);

    
    } 
}
