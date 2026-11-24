package org.example;

import org.example.account.AccountService;
import org.example.config.ApplicationConfiguration;
import org.example.user.User;
import org.example.user.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
        UserService userService = context.getBean(UserService.class);
        userService.createUser("Logging--");
        System.out.println(userService.showAllUsers());
        for (User user : userService.showAllUsers()){
            System.out.println(user.toString());
        }
        AccountService accountService = context.getBean(AccountService.class);

    }
}
