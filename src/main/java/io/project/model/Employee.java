package io.project.model;

import lombok.*;

@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Employee {

    @EqualsAndHashCode.Include
    private int id;
    private String firstName;
    private String lastName;
    private int salary;
}
