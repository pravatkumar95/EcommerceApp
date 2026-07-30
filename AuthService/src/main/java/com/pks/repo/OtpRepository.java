package com.pks.repo;

import com.pks.entity.OtpDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpDetails,Long> {

    @Query(value="select * from otp_details  where login_id=:loginId ORDER BY id DESC LIMIT 1",nativeQuery=true)
    Optional<OtpDetails>  findLatestOtpDetails(String loginId);

}
