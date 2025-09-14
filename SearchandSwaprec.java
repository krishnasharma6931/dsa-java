public class SearchandSwaprec {
    public static void main(String[] args) {
        String r  = searchAndReplace("Hello", 'l', 'x');
        System.out.println(r);
        
    }
    static String searchAndReplace(String str, char search, char replace){
        if(str.length()==0){
            return "";
        }
        String old = searchAndReplace(str.substring(1),'l', 'x');
        char firstchar = str.charAt(0);
        if(firstchar==search){
            return replace+old;
        }else{
            return firstchar + old;
        }
        //String old + str1.substring(1);


    }
}
