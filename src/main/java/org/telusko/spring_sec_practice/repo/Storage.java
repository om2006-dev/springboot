package org.telusko.spring_sec_practice.repo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;
import org.telusko.spring_sec_practice.model.Users;
@Repository
public interface Storage extends JpaRepository<Users,Integer> {


    Users findByUsername(String username);

}
