package com.employeehub.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="departments")
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=100) @Column(nullable=false,unique=true,length=100) private String name;
 @Size(max=500) @Column(length=500) private String description;
 @Size(max=100) @Column(length=100) private String manager;
 @JsonIgnore @OneToMany(mappedBy="department") private List<Employee> employees=new ArrayList<>();
 public Department(){} public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public String getManager(){return manager;} public void setManager(String v){manager=v;}
}
