package com.cqepc.info;

/**
 * ClassName:UserTest
 * Package Name:com.cqepc.info
 * Description:
 * Date:2026/2/4
 * Auther:hejun
 * Version:V1.0
 */
public class UserTest {
    static void main(String[] args) {
        User user = new User();
        user.setAge(50);
        user.setName("hejun 哈哈");
        user.setEmail("hejun@cqepc.edu.cn");

        int age = user.getAge();
        String name = user.getName();
        String email = user.getEmail();
        System.out.println("email = " + email);
        System.out.println("age = " + age);
        System.out.println("name = " + name);
    }
}
