package tdd;


import java.util.Map;

public class UserServiceImpl implements UserService {

    private LdapService ldapService;

    public UserServiceImpl(LdapService ldapService) {
        this.ldapService = ldapService;
    }

    @Override
    public boolean validate(User user) {

        if (user == null) {
            return false;
        }

        if (user.getUsername() == null || user.getPassword() == null) {
            return false;
        }

        if (!ldapService.exists(user.getUsername())) {
            return false;
        }

        return ldapService.isValid(user.getUsername(), user.getPassword());
    }
}