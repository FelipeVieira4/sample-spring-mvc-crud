package com.course.appCrud.Entity;

import org.springframework.boot.context.properties.bind.Name;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "table_employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotNull(message = "Nome do empregado é obrigatório!")
    @NotBlank(message = "Nome do empregado é obrigatório!")
    //@Pattern(regexp = "^[a-zA-Záéúíóãẽũĩõ ]+$")
    @Column(name = "name",nullable = false)
    private String name;

    @NotNull(message = "Email do empregado é obrigatório!")
    @Email(message = "Email do empregado é inválido!")
    @Column(name = "email",nullable = false)
    private String email;

    public Employee() {}
    public Employee(String name, String email){
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
