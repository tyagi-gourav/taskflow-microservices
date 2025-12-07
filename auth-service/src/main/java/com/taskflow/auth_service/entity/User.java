package com.taskflow.auth_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

import java.time.LocalDate;

@Entity
@Setter
@Getter
public class User {
    @Id
    private int id;
    @NotNull
    private String name;
    @NotNull@UniqueElements
    private String email;
    @NotNull
    private String password;
    private String Role;
    private LocalDate createdAt;

}
