package UserCreatorServiceImplTest;

import Tarea.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserCreatorServiceImplTest {

    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private UserCreatorService userCreatorService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        roleRepository = mock(RoleRepository.class);
        userCreatorService = new UserCreatorServiceImpl(userRepository, roleRepository);
    }

    @Test
    void createUserSuccess() {
        RoleDO role = new RoleDO(1, "ADMIN");

        UserDO user = new UserDO(null, "luis", "luis@test.com", "Luis", "Lopez", List.of(role));

        when(userRepository.existsByUsername("luis")).thenReturn(false);
        when(userRepository.existsByEmail("luis@test.com")).thenReturn(false);
        when(roleRepository.existsById(1)).thenReturn(true);

        String result = userCreatorService.create(user);

        assertEquals("Usuario creado correctamente", result);
    }

    @Test
    void createUserUsernameAlreadyExists() {
        RoleDO role = new RoleDO(1, "ADMIN");

        UserDO user = new UserDO(null, "luis", "luis@test.com", "Luis", "Lopez", List.of(role));

        when(userRepository.existsByUsername("luis")).thenReturn(true);

        String result = userCreatorService.create(user);

        assertEquals("El username ya existe", result);
    }

    @Test
    void createUserEmailAlreadyExists() {
        RoleDO role = new RoleDO(1, "ADMIN");

        UserDO user = new UserDO(null, "luis", "luis@test.com", "Luis", "Lopez", List.of(role));

        when(userRepository.existsByUsername("luis")).thenReturn(false);
        when(userRepository.existsByEmail("luis@test.com")).thenReturn(true);

        String result = userCreatorService.create(user);

        assertEquals("El email ya existe", result);
    }

    @Test
    void createUserWithoutRoles() {
        UserDO user = new UserDO(null, "luis", "luis@test.com", "Luis", "Lopez", List.of());

        when(userRepository.existsByUsername("luis")).thenReturn(false);
        when(userRepository.existsByEmail("luis@test.com")).thenReturn(false);

        String result = userCreatorService.create(user);

        assertEquals("Debe enviar al menos un rol", result);
    }

    @Test
    void createUserRoleDoesNotExist() {
        RoleDO role = new RoleDO(99, "UNKNOWN");

        UserDO user = new UserDO(null, "luis", "luis@test.com", "Luis", "Lopez", List.of(role));

        when(userRepository.existsByUsername("luis")).thenReturn(false);
        when(userRepository.existsByEmail("luis@test.com")).thenReturn(false);
        when(roleRepository.existsById(99)).thenReturn(false);

        String result = userCreatorService.create(user);

        assertEquals("El rol no existe", result);
    }
}