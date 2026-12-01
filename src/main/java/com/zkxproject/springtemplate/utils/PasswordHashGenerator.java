package com.zkxproject.springtemplate.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Scanner;

public class PasswordHashGenerator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入要设置的管理员密码：");
        String password = sc.nextLine();

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String hash = encoder.encode(password);

        System.out.println("生成的hash密码是：");
        System.out.println(hash);

        System.out.println("校验结果：");
        System.out.println(encoder.matches(password, hash));
    }
}
