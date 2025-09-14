public class ArraySorted {
    static boolean isSorted(int arr[], int index){
        if(arr.length-1 == index){
            return true;
        }
        if(arr[index]>arr[index+1]){
            return false;
        }
        return isSorted(arr, index+1);
        // if(arr[index]<arr[index+1]){
        // int first = arr[index];
        // int second= isSorted(arr[],index+1);

        }
    public static void main(String[] args) {
      int arr[] = {10,20,30,40,50};
      System.out.println(isSorted(arr,0)?"Sorted" : "Not Soretd"); 
    }
}
