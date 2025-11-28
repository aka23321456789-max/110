import pojo.Dog;
import pojo.JinMao;

public class Main {
    public static void main(String[] args) {
        //多态模板代码
        Dog j1 = new JinMao("小黄", "黄色","包子");

        //调用方法，获取名字
        who(j1);

    }




    static void who(Dog d){//写父类，传入子类对象

        System.out.println("我是"+d.getName());
    }

}