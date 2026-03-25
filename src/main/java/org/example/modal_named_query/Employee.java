package org.example.modal_named_query;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@NamedQueries(
        {
                @NamedQuery(
                        name = "findEmployeeByName",
                        query = "from Employee e where e.name = :name"
                )
        }
)

@Entity
@Table(name="employee")
public class Employee {

    public String toString(){return id+" "+name+" "+salary;}

    int id;
    String name;
    String salary;
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }
}
