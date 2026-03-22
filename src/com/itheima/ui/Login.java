package com.itheima.ui;
import java.util.Scanner;
public class Login {
    //此方法为游戏的登录注册页面
    public void strat(){
        while (true) { //ctrl+alt+T选择对应语句包裹代码
            System.out.println("游戏的登录注册页面打开了QAQ");
            System.out.println("================");
            System.out.println("欢迎来到文字格斗游戏");
            System.out.println("================");
            System.out.println("请选择操作:1登录 2注册 3退出");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();//ctrl+alt+v自动生成左边变量

            switch(choose){
                case "1" -> login();
                case "2" -> register();
                case "3" -> {
                    System.out.println("用户选择退出操作");
                    System.exit(0);
                }//0 表示正常退出 非0 表示异常退出
                default -> System.out.println("输入有误，请重新输入");

            }
        }
    }
    //登录的操作
    public void login(){
        System.out.println("用户选择登录");
    }
    //注册操作
    public void register(){
        System.out.println("用户选择注册");
    }
}
