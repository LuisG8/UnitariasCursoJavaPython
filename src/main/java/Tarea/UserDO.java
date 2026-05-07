package Tarea;
import java.util.List;

public class UserDO {
    private Integer id;
    private String username;
    private String email;
    private String name;
    private String lastname;
    private List<RoleDO> roles;

    public UserDO(Integer id, String username, String email, String name, String lastname, List<RoleDO> roles) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.name = name;
        this.lastname = lastname;
        this.roles = roles;
    }

    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getLastname() {
        return lastname;
    }

    public List<RoleDO> getRoles() {
        return roles;
    }
}
