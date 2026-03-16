import java.awt.*;
//public 
public class EXstring1 {
    public static void main(String[] args) {
//        Frame frame = new Frame();
        String str3 = "i love JaVa";
        System.out.println("str3.length() = " + str3.length());
        System.out.println("str3 = " +str3.substring(2));
        System.out.println("str3.indexOf(\"j\") = " + str3.indexOf("j"));
        String str4 = "c:\\program\\plane\\ticket\\nk.jpg";
        int index = str4.lastIndexOf("\\");
        System.out.println("index = " + index+1);
        System.out.println(str4.substring(index+1));
        System.out.println(str3.concat(str4));

    }
}
