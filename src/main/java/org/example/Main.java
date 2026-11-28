package org.example;

import org.example.account.Account;
import org.example.account.AccountService;
import org.example.config.ApplicationConfiguration;
import org.example.console.OperationsConsoleListener;
import org.example.user.User;
import org.example.user.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
        OperationsConsoleListener listener = context.getBean(OperationsConsoleListener.class);
        listener.initListener();
        listener.startListening();
//        UserService userService = context.getBean(UserService.class);
//        userService.createUser("Logging--");
//        System.out.println(userService.showAllUsers());
//        for (User user : userService.showAllUsers()){
//            System.out.println(user.toString());
//        }
//        AccountService accountService = context.getBean(AccountService.class);
//
//        Account account = accountService.findAccountById(1).orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=\" + idAccount + \" не найден"));;
//        System.out.println("До пополнения"+account.getMoneyAmount());
//        accountService.deposit(1, 999);
//        System.out.println("После пополнения"+account.getMoneyAmount());
//        accountService.withdraw(1, 1500);
//        System.out.println("После снятия"+account.getMoneyAmount());

    }
}
