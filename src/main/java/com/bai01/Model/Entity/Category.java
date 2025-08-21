package com.bai01.Model.Entity;

import jdk.internal.vm.annotation.Stable;
import lombok.*;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int categoryId;

    @Column(name = "category_name",columnDefinition = "varchar(100)",nullable = false, unique = true)
    private String categoryName;

    @Column(name = "category_description", columnDefinition = "text", nullable = false)
    private String categoryDescription;

    @Column(name = "category_status", columnDefinition = "bit default(1)")
    private boolean categoryStatus;
}

