package com.scaler.splitwise.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name="user_splitwise")
public class User extends BaseModel {
    private String name;
    private String email;
    private String password;
    @ManyToMany(mappedBy = "members")
    private List<Group> groups;
}
