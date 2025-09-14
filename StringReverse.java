public class StringReverse {
    public static void main(String[] args) {
        String reversed = reverse("amit");
        System.out.println(reversed);
        
    }
    static String reverse(String str){
        if(str.length()==0){
            return "";

        }
        String old =reverse(str.substring(1));
        return old + str.charAt(0);
    }
}
