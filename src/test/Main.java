package test;

public class Main {
    public static void main(String[] args) {

        Role r1=new Role(100, "牛魔");
        Role r2=new Role(100, "李四");
        while(true){
            r1.attack(r2);
            if(r2.blood==0){
                System.out.println(r1.getName()+"KO了"+r2.getName());
                break;
            }
            r2.attack(r1);
            if(r1.blood==0){
                System.out.println(r2.getName()+"KO了"+r1.getName());
                break;
            }
        }

    }
}