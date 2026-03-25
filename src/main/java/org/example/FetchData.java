package org.example;

import javax.persistence.TypedQuery;
import java.util.*;

import org.example.modal.Author;
import org.hibernate.*;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class FetchData {
    public static void main(String[] args) {

        StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();

        SessionFactory factory=meta.getSessionFactoryBuilder().build();
        Session session=factory.openSession();

        TypedQuery query=session.createQuery("from Author");
        List<Author> list=query.getResultList();

        Iterator<Author> itr=list.iterator();
        while(itr.hasNext()){
            Author q=itr.next();
            System.out.println("Author Name: "+q.getName());
        }

        session.close();
        System.out.println("success");
        /*
        // HQL query with a join
            String hql = "SELECT p, a FROM Person p JOIN p.address a";
            Query<Tuple> query = session.createQuery(hql, Tuple.class);
         */
    }
}
