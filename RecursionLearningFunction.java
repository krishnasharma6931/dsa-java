public class RecursionLearningFunction{
    static void show(int n){
        if(n==0){
            return;
        }
        System.out.println("krishna"+n);//pre logic 
        show(n-1);//n-1
        //Post logic - Backtracking
        System.out.println("Laiq "+n);
    }
    public static void main(String[] args) {
        show(5);
    }
    
}