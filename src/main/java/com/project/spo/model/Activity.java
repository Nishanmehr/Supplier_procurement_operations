package com.project.spo.model;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.catalina.User;

@Table(name = "activites")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Activity extends GlobalRecord{
    private String activityId;
    private String comment;
    @ManyToOne
    private User user;
}
