package org.example.account;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class AccountService {
    private int idCounter = 0;
    private final AccountProperties accountProperties;
    private final Map<Integer, Account> accountMap = new HashMap<>();

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
    }

    public Account createAccount(int userId) {
        if (userId < 1)
            throw new IllegalArgumentException("userId не может быть <0");

        idCounter++;
        accountMap.put(idCounter, new Account(idCounter, userId, accountProperties.getDefaultAmount()));
        return accountMap.get(idCounter);
    }

    public void deposit(int idAccount, int amount) {

        validateId(idAccount);
        if (amount <= 0)
            throw new IllegalArgumentException("Сумма не может быть <=0");
        if (!accountMap.containsKey(idAccount))
            throw new IllegalArgumentException("Запрашиваемый счет idAccount=" + idAccount + " не найден");

        Account targetAccount = findAccountById(idAccount)
                .orElseThrow(() -> new IllegalArgumentException("Запрашиваемый счет idAccount=\" + idAccount + \" не найден"));

        targetAccount.setMoney(targetAccount.getMoneyAmount() + amount);
    }

    public Optional<Account> findAccountById(int idAccount) {
        validateId(idAccount);
        return Optional.ofNullable(accountMap.get(idAccount));
    }

    public void validateId(int idAccount) {
        if (idAccount < 1)
            throw new IllegalArgumentException("idAccount не может быть <1");
    }
}