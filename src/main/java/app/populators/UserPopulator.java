package app.populators;

import app.security.daos.SecurityDAO;
import app.security.entities.User;
import dk.bugelhartmann.UserDTO;

import java.util.HashSet;
import java.util.Set;

public class UserPopulator implements IPopulate<User, SecurityDAO> {
    private final SecurityDAO dao;

    public UserPopulator(SecurityDAO dao) {
        this.dao = dao;
    }


    @Override
    public Set<User> populateAndPersist(SecurityDAO dao) {

        Set<User> users = new HashSet<>();

        User normalUser = dao.createUser("Consumer", "password123");
        users.add(normalUser);

        User adminUser = dao.createUser("admin", "adminpass123");
        users.add(adminUser);

        //adding role to a user via DTO
        dao.addRole(new UserDTO(adminUser.getUsername(), adminUser.getRolesAsStrings()), "admin");

        return users;
    }

}
