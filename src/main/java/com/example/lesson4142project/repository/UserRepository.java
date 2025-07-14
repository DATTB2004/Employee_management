package com.example.lesson4142project.repository;

import com.example.lesson4142project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    User findByUsername(String username);

    @Query(value = "select upper(concat('role_',r.role_code)) \"roleName\" from employee_management.users u\n" +
            "join employee_management.user_roles ur on\n" +
            "\tur.id_user = u.id_user\n" +
            "join employee_management.roles r on \n" +
            "\tr.id_role = ur.id_role\n" +
            "where u.id_user = :idUser",nativeQuery = true)
    List<String> getListRoleByUserId(@Param("idUser") Long idUser);
}
