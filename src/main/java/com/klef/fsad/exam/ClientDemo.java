package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        // INSERT RECORD
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Library lib = new Library();

        lib.setName("Java Programming");
        lib.setDescription("Hibernate Library Example");
        lib.setDate(new Date());
        lib.setStatus("Available");

        session.save(lib);

        tx.commit();
        session.close();

        System.out.println("Record Inserted Successfully");



        // DELETE RECORD

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        Library l = session2.get(Library.class,1);

        if(l != null)
        {
            session2.delete(l);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();
        session2.close();
    }
}