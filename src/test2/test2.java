package test2;

import java.util.Scanner;

public class test2 {
    public static void main(String[] args) {
        phone[] arr=new phone[3];
        int sum=0;
        Scanner sc=new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            phone p=new phone();
            System.out.println("请输入手机品牌");
            String brand = sc.next();
            p.setBrand(brand);
            System.out.println("请输入手机颜色");
            String color = sc.next();
            p.setColor(color);
            System.out.println("请输入手机价格");
            int price = sc.nextInt();
            sum+=price;
            p.setPrice(price);
            arr[i]=p;
        }
        int avg=sum/arr.length;

            System.out.println(avg);
        
    }


}
