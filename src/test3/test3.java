package test3;

public class test3 {
    public static void main(String[] args) {
        Student[] arr=new Student[3];
        Student stu1=new Student(1,"老夏",22);
        Student stu2=new Student(2,"李四",20);
        Student stu3=new Student(3,"王五 ",24);
        arr[0]=stu1;
        arr[1]=stu2;
        arr[2]=stu3;

        Student stu4=new Student(4,"赵六 ",24);
        boolean flag=contains(arr,stu4.getId());
        if(flag){
            System.out.println("id已存在");
        }else{

            int count=getcount(arr);
                if(count==arr.length){
                    Student[] newarr=createnewarr(arr);
                    newarr[count]=stu4;
                    print(newarr);



                }else {
                    arr[count]=stu4;
                    print(arr);
                }
            }

        }

    public static void print(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].getName()+arr[i].getId()+arr[i].getAge());
        }

    }
    public static int getcount(Student[] arr){
        int count=0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=null){
                count++;
            }
        }
        return count;

    }
    public static Student[] createnewarr(Student[] arr){
        Student[] newarr=new Student[arr.length+1];
        for (int i = 0; i < arr.length; i++) {
            newarr[i]=arr[i];
        }
        return newarr;
    }
    public static boolean contains(Student[] arr,int id){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=null){
                if(id==arr[i].getId()){
                    return true;
                }
            }

        }
        return  false;

    }

}
