package test5;

import java.util.StringJoiner;

public class test5 {
    public static void main(String[] args) {
        //“12345678”
        //“12345”
        StringBuilder sb = new StringBuilder();
        sb.append("abc").append("sff");
        System.out.println(sb);
        StringJoiner sj = new StringJoiner(",", "", "");
        sj.add("abc").add("sdd");
        System.out.println(sj);
        String s = sb.toString().substring(0, 1);
        System.out.println(s);
        String a = "1234";
        String b = "123";
        int num1=getnum(a);
        System.out.println(a);
        int num2=getnum(b);
        System.out.println(b);
        int result=num1*num2;
        System.out.println(result);

    }
    public static int getnum(String n){
        int num1 = 0;
        for (int i = 0; i < n.length(); i++) {
            int number = n.charAt(i);
            int c = number - '0';
                num1 = num1*10 + c ;
        }
        return num1;
    }
}
