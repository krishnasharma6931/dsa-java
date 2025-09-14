public class ArrayTraverse {
    static void traverse(int arr[], int index){
        if(index == arr.length){
            return;
        }
        System.out.println(arr[index]);
        index++;
        traverse(arr, index);

    }
    public static void main(String[] args) {
        int arr[]={10,20,30,40};
        traverse(arr, 0);
    }
}
