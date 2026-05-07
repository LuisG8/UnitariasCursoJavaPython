package UserServiceImplTest;



import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import tdd.LdapService;
import tdd.User;
import tdd.UserService;
import tdd.UserServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class UserServiceImplTest {

    private UserService userService;

    @Mock
    private LdapService ldapService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userService = new UserServiceImpl(ldapService);
    }

    @AfterEach
    void tearDown() {
        userService = null;
    }

    @Test
    public void testValidate() {

        when(ldapService.exists("gsegura")).thenReturn(true);
        when(ldapService.isValid("gsegura", "password")).thenReturn(true);

        User user = new User("gsegura", "password");

        boolean isValid = userService.validate(user);

        assertTrue(isValid);
    }

    @Test
    public void testValidate_invalidPassword() {

        when(ldapService.exists("gsegura")).thenReturn(true);
        when(ldapService.isValid("gsegura", "wrongpassword")).thenReturn(false);

        User user = new User("gsegura", "wrongpassword");

        boolean isValid = userService.validate(user);

        assertFalse(isValid);
    }

    @Test
    public void testValidate_userNotFound() {

        when(ldapService.exists("unknown")).thenReturn(false);

        User user = new User("unknown", "password");

        boolean isValid = userService.validate(user);

        assertFalse(isValid);
    }

    @Test
    public void testValidate_null() {

        User user = null;

        boolean isValid = userService.validate(user);

        assertFalse(isValid);
    }

    @Test
    public void testValidate_usernameNull() {

        User user = new User(null, "password");

        boolean isValid = userService.validate(user);

        assertFalse(isValid);
    }

    @Test
    public void testValidate_passwordNull() {

        User user = new User("gsegura", null);

        boolean isValid = userService.validate(user);

        assertFalse(isValid);
    }
}