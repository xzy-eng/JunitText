package test;

import java.util.Random;

public class Role {
    int blood;
    String name;

    public Role() {
    }

    public Role(int blood, String name) {
        this.blood = blood;
        this.name = name;
    }


    public  void attack(Role role){
       Random r=new Random();
       int hurt=r.nextInt(20);
       int remainblood;
       remainblood=role.getBlood()-hurt;
        remainblood= remainblood < 0 ? 0 : remainblood;
        role.setBlood(remainblood);
        System.out.println(this.getName()+"打了"+ role.getName()+"一下,"+"造成了"+hurt+"点伤害,"+ role.getName()+"还剩"+remainblood+"点血量");
   }

    /**
     * 获取
     * @return blood
     */
    public int getBlood() {
        return blood;
    }

    /**
     * 设置
     * @param blood
     */
    public void setBlood(int blood) {
        this.blood = blood;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return "test.Role{blood = " + blood + ", name = " + name + "}";
    }
}
