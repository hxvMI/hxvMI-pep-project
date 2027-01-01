package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Model.Account;
import Util.ConnectionUtil;

/** Executes account queries using JDBC prepared statements and maps database rows to account objects. */
public class AccountDAO {

    Connection conn = ConnectionUtil.getConnection();

    public boolean isUsernameAvailable(String username) {
        String query = "SELECT COUNT(username) AS count FROM account WHERE username = ?;";

        try {
            PreparedStatement pStatement = conn.prepareStatement(query);
            pStatement.setString(1, username);

            ResultSet res = pStatement.executeQuery();
            res.next();
            int count = res.getInt("count");

            return count == 0; // Returns true if username is free
        } catch (SQLException e) {
            System.out.println("Error in AccountDAO hasDupUsername");
            e.printStackTrace();
            return false;
        }
    }

    public Account createNewAccount(String username, String password) {

        if (isUsernameAvailable(username) == false) return null;

        String query = "INSERT INTO account(username, password) VALUES(?, ?);";
        int rowsAffected = 0;

        try {
            PreparedStatement pStatement = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
            pStatement.setString(1, username);
            pStatement.setString(2, password);

            rowsAffected = pStatement.executeUpdate();

            // Retrieve the database-generated account ID.
            if (rowsAffected > 0) {
                ResultSet res = pStatement.getGeneratedKeys();

                if (res.next()) {
                    int id = res.getInt(1);
                    return new Account(id, username, password);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error in AccountDAO createNewAccount");
            e.printStackTrace();
            return null;
        }

        return null;
    }

    public Account login(String username, String password) {
        String sql = "SELECT * FROM account where username = ? AND password = ?";

        try {
            PreparedStatement pStatement = conn.prepareStatement(sql);
            pStatement.setString(1, username);
            pStatement.setString(2, password);

            ResultSet res = pStatement.executeQuery();

            if (res.next()) {
                int id = res.getInt("account_id");
                return new Account(id, username, password);
            }
        } catch (SQLException e) {
            System.out.println("Error in AccountDAO login");
            e.printStackTrace();
            return null;
        }

        return null;
    }

    public boolean accountExistsById(int account_id) {
        String query = "SELECT * FROM account WHERE account_id = ?;";

        try {
            PreparedStatement pStatement = conn.prepareStatement(query);
            pStatement.setInt(1, account_id);

            ResultSet res = pStatement.executeQuery();
            if (res.next()) return true;
        } catch (SQLException e) {
            System.out.println("Error in AccountDAO hasDupUsername");
            e.printStackTrace();
            return false;
        }

        return false;
    }
}
