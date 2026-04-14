package com.pks.entity;
import jakarta.persistence.*;
import lombok.Data;
@Data
@Table(name="role_master")
@Entity
public class RoleMaster {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer roleId;
    @Column(nullable = false,unique=true)
    private String roleName;
    private String description;
    private Boolean active=true;

}
