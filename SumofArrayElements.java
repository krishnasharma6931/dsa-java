public class SumofArrayElements {
    static int doSum(int arr[],int index){
        if(arr.length == index){
            return 0;
        }
        int sum1= doSum(arr, index+1);
        sum1= sum1 +arr[index];
        return sum1;
    }
    public static void main(String[] args) {
        int arr[] ={10,20,30,40,50};
        int sum = doSum(arr, 0);
        System.out.println(sum);
    }
}
