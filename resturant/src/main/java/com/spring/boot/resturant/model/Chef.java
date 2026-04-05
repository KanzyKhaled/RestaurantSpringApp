package com.spring.boot.resturant.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Chef {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String spec;
    @Column(nullable = false)
    private String logoPath;
    @Column(nullable = false)
    private String faceLink;
    @Column(nullable = false)
    private String tweLink;
    @Column(nullable = false)
    private String instaLink;
}

