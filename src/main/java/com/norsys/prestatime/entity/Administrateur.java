package com.norsys.prestatime.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "administrateurs")
public class Administrateur extends User {

    private String email;

    @Temporal(TemporalType.DATE)


    // Getters et setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

}
