package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString
public class CourseRequirements {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long reqId;
    private List<String> requirements;
    @ManyToOne()
    private Course course;

}
