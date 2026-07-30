package com.pks.repo;

import com.pks.entity.UserTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserTable,Long> {


    Optional<UserTable> findByLoginId(String loginId);
}
