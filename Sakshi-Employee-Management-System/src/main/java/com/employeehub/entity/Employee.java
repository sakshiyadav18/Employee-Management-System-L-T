package com.employeehub.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="employees")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=100) @Column(nullable=false,length=100) private String name;
 @NotBlank @Email @Size(max=150) @Column(nullable=false,unique=true,length=150) private String email;
 @NotBlank @Pattern(regexp="^[+0-9() .-]{7,20}$",message="Enter a valid phone number") @Column(nullable=false,length=20) private String phone;
 @NotBlank @Size(max=100) @Column(nullable=false,length=100) private String designation;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="department_id",nullable=false) private Department department;
 @NotNull @PastOrPresent @Column(name="joining_date",nullable=false) private LocalDate joiningDate;
 @NotNull @DecimalMin("0.0") @Digits(integer=10,fraction=2) @Column(nullable=false,precision=12,scale=2) private BigDecimal salary;
 @NotNull @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private EmployeeStatus status=EmployeeStatus.ACTIVE;
 public Employee(){}
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getDesignation(){return designation;} public void setDesignation(String v){designation=v;} public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;} public LocalDate getJoiningDate(){return joiningDate;} public void setJoiningDate(LocalDate v){joiningDate=v;} public BigDecimal getSalary(){return salary;} public void setSalary(BigDecimal v){salary=v;} public EmployeeStatus getStatus(){return status;} public void setStatus(EmployeeStatus v){status=v;}
}
