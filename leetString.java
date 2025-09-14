public class leetString {
        public static void main(String[] args) {
            String []str = "hello";
            String x = reverseString(str);
            System.out.println(x);
    
        }
    
        public void reverseString(char[] s) {
            helper(s,0,s.length-1)
        }
    
        void helper(char[] s, int i, int j) {
            if(i>=j){
                return;
            }
    
            //int i =0;
            //int j= 4;
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j++;
            helper(s,i,j);
        }
    
    }
}
