public class LinearSearchrec {
    static int search(int arr[], int index, int val){
        if(index == arr.length){
                    return -1;
                }
                int count = search(arr, index+1, val);
                if(arr[index]==val){
                    count++;
                }
                return count;
                
                             
                
        

    }
    public static void main(String[] args) {
        int arr[]= {90,100,30,88,55,100,88,77,88};
        int value=88;
        // int fs = count;
        int index = search(arr, 0, value);
        // System.out.println(index>=0 ? "Found" : "Not Found");
        System.out.println(index);
        
    }
}
