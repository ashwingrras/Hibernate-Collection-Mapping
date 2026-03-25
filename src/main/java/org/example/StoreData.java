package org.example;

import org.example.modal.Author;
import org.example.modal.Book;
import org.hibernate.*;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class StoreData {
    public static void main(String[] args) {

        StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();

        SessionFactory factory=meta.getSessionFactoryBuilder().build();
        Session session=factory.openSession();

        Transaction t=session.beginTransaction();

        Book book = new Book();
        book.setTitle("Hibernate in Action");

        Author author1 = new Author();
        author1.setName("Gavin King");
        book.getAuthors().add(author1);

        Author author2 = new Author();
        author2.setName("Christian Bauer");
        book.getAuthors().add(author2);

        session.persist(book);

        t.commit();
        session.close();
        System.out.println("success");
    }
}
