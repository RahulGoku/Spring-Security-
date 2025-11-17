package com.session.Auth.repository;

import com.session.Auth.Entity.Users;
import jakarta.websocket.server.PathParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {


    //@Query("Select username,password from users where username=?1")
    Users findByUserName(String name);

}
