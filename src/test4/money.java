package test4;

import java.util.Scanner;

public class money {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数字");
        int money = sc.nextInt();
        String result = "";
        while (true) {
            int ge = money % 10;
            String daxie = remoney(ge);
            result = daxie + result;

            money = money / 10;

            if (money == 0) {
                break;
            }
        }
        int count=7-result.length();
        for (int i = 0; i < count; i++) {
            String c="零";
            result=c+result;
        }
        String[] arr={"佰","佰","佰","佰","佰","佰","佰"};
        System.out.println(result);
        for (int i = 0; i < result.length(); i++) {
           char c= result.charAt(i);
           ;
            System.out.print(c+arr[i]);
        }
    }

    public static String remoney(int number) {
        String[] somoney = {"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒"};
        return somoney[number];
    }

}
