package Service;

import Model.Account;

/** Defines the account operations used by the controller. */
public interface AccountService {

    Account createNewAccount(Account account);

    Account login(Account account);
}
