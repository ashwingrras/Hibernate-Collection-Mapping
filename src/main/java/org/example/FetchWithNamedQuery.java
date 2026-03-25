package org.example;

import java.util.*;
import javax.persistence.*;

import org.example.modal_without_annotation.Employee;
import org.hibernate.*;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class FetchWithNamedQuery
{
    public static void main(String[] args) {

        StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();

        SessionFactory factory=meta.getSessionFactoryBuilder().build();
        Session session=factory.openSession();

        //Hibernate Named Query
        TypedQuery query = session.getNamedQuery("findEmployeeByName");
        query.setParameter("name","Devashish");

        //TODO with annotation file
        /*
        List<Employee> employees=query.getResultList();
        Iterator<Employee> itr=employees.iterator();
        while(itr.hasNext())
        {
            Employee e=itr.next();
            System.out.println(e);
        }
        */
        List<Employee> employees=query.getResultList();
        for (Employee e : employees)
        {
            System.out.println(e.getName());
        }
        session.close();
        System.out.println("success");
    }
}
