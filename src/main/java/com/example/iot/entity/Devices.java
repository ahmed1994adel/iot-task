package com.example.iot.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Entity
@Table(name = "devices")
public class Devices {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",nullable = false)
    private Integer id = 0;

    @Column(name = "unique_code",nullable = false,length = 7,unique = true)
    private Integer unique_code;

    @Column(name = "status",nullable = false)
    private String status = "READY";

    @Column(name = "temperature",nullable = false)
    private Integer temperature = -1;

}
