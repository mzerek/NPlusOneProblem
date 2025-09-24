package com.mzerek.nplusone.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.List;

@RequiredArgsConstructor
@Getter
@Setter
@Entity
public class Person {
    @Id
    @GeneratedValue
    private Long id;

    private String username;

    @OneToMany(mappedBy = "userid")
    @Fetch(FetchMode.JOIN)
    private List<Address> addresses;
}
