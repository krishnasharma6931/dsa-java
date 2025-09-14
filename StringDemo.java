import java.math.BigInteger;
import java.text.DateFormat;
import java.util.Date;

public class StringDemo extends Object {
    public static void main(String[] args) {
        BigInteger x = new BigInteger("333333333333333331111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111");
        BigInteger v = new BigInteger("333333333333333331111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111");
        BigInteger h = x.add(v);
        System.out.println(h);
        System.out.println(x);
        Date date = new Date();
        DateFormat df = DateFormat.getDateInstance();
        System.out.println(df);
        System.out.println(date);
        //StringBuilder s1 = StringBuilder();
        StringBuffer sb = new StringBuffer();
        System.out.println(sb.capacity());
        sb.append("x");
        sb.append("e");
        sb.append("sssssssssssssssssdddddddddddddddddddddddddddddddddddddddddsssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssss");
        System.out.println(sb.length());
        System.out.println(sb.capacity()); 
        System.out.println(sb.capacity());
        StringDemo d = new StringDemo();
        d.equals(d);
        String a = "Amit".intern();//.intern();
        String b = "Amit";
        String c = new String("Amit").intern();
        System.out.println(a == b);
        System.out.println(a == c);
        b = "Ram";
        System.out.println(a == b);
        System.out.println(a.equals(c));
        System.out.println(a.equalsIgnoreCase(c));
        System.out.println(a.compareTo(b));
    }
    
}
