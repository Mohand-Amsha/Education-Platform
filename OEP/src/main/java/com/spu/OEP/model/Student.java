package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Collection;

@Entity
@Getter
@Setter
public class Student extends User{
    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL)
    private Collection<Followers> followers;
    @OneToMany(mappedBy = "student",cascade = CascadeType.ALL)
    private Collection<Enrollment> enrollments;

}
