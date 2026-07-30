package com.pks.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Table(name="OtpDetails")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OtpDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String loginId;

    private String otp;
    private LocalDateTime expiryTime;
    private boolean verified;
    private Integer attempt;

}
