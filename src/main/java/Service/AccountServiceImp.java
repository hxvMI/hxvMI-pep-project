package Service;

import DAO.AccountDAO;
import Model.Account;

/** Validates account input and delegates database operations to AccountDAO. */
public class AccountServiceImp implements AccountService {

    AccountDAO accountDAO = new AccountDAO();

    @Override
    public Account createNewAccount(Account account) {
        if (account.getUsername().isBlank()) return null;
        if (account.getPassword().length() < 4) return null;

        return accountDAO.createNewAccount(account.getUsername(), account.getPassword());
    }

    @Override
    public Account login(Account account) {
        if (account.getUsername().isBlank() || account.getPassword().isBlank()) return null;

        return accountDAO.login(account.getUsername(), account.getPassword());
    }
}
