package Tarea;

public interface UserRepository {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    UserDO save(UserDO user);
}