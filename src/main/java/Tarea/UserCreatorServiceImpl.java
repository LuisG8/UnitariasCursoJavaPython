package Tarea;

public class UserCreatorServiceImpl implements UserCreatorService {

    private UserRepository userRepository;
    private RoleRepository roleRepository;

    public UserCreatorServiceImpl(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public String create(UserDO user) {

        if (userRepository.existsByUsername(user.getUsername())) {
            return "El username ya existe";
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            return "El email ya existe";
        }

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            return "Debe enviar al menos un rol";
        }

        for (RoleDO role : user.getRoles()) {

            if (!roleRepository.existsById(role.getId())) {
                return "El rol no existe";
            }
        }

        userRepository.save(user);

        return "Usuario creado correctamente";
    }
}