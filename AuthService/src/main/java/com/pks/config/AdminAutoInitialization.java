package com.pks.config;

import com.pks.entity.Admin;
import com.pks.entity.UserRole;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDateTime;
@Configuration
public class AdminAutoInitialization {

    @PostConstruct
    public void init(){
        Admin admin=new Admin();
        admin.setLoginId("ADMIN123");
        admin.setEmail("pravatkumar9595@gmail.com");
        admin.setName("pravat");
        admin.setRole(UserRole.ADMIN);
        admin.setCreatedOn(LocalDateTime.now());
        admin.setCreatedBy(1L);


    }
}
