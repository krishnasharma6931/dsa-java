import java.util.Arrays;

public class Arrayindex{
        // if(index == arr.length){
        //             return -1;
        //         }
        //         int count = searchOccur(arr, index+1, val);
        //         if(arr[index]==val){
        //             count++;
        //             int x = index;
        //         }
        //         return count;
            
              static int[] Occur(int arr[], int index, int val, int count){
                if(arr.length==index){
                    int result[] =new int[count];
                    return result;
                }
                if(arr[index]==val){
                    count++;
                }
                int result[]= Occur(arr, index+1, val, count);
                if(arr[index]==val){
                    result[count-1]= index;
                }
                return result;
            }
                static int[] searchOccur(int arr[], int index, int val){
                    return Occur(arr, index, val, 0);
                //Occur(arr, index+1, val);
        }
    
            
          
    public static void main(String[] args) {
        int arr[]= {90,100,30,88,55,100,88,77,88};
        int value=88;
        // int fs = count;
        int result[] = searchOccur(arr, 0, value);
        // System.out.println(index>=0 ? "Found" : "Not Found");
        //System.out.println(index);
        //int fs = Occur(arr, 0, value);
        System.out.println(Arrays.toString(result));
        
    }
}


