public class SubSequence {
    static void SubSeq(String str, String result){
        if(str.length()==0){
            System.out.println(result);
            return;
        }
        SubSeq(str.substring(1), result+str.charAt(0));
        SubSeq(str.substring(1), result);
    }
    public static void main(String[] args) {
        SubSeq("amit", "");
    }
    
}








