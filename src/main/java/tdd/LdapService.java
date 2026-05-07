package tdd;

public interface LdapService {

    boolean exists(String username);

    boolean isValid(String username, String password);
}