package org.example.app.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Employee {

    private Long id;

    private String firstName;

    private String lastName;

    private String position;

    private String phone;

    public Employee(String firstName, String lastName, String position, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.phone = phone;
    }

    public boolean hasId() {
        return id != null;
    }
}
