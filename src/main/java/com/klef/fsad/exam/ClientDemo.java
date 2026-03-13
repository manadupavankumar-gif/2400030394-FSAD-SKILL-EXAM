package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration().configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Shipment s = new Shipment();
        s.setName("Kumar");
        s.setStatus("Active");
        s.setDate(new Date());

        session.persist(s);   

        tx.commit();
        System.out.println("Record Inserted");

        Transaction tx2 = session.beginTransaction();

        Query<?> q = session.createQuery("delete from Shipment where id=:sid");
        q.setParameter("sid",1);

        int result = q.executeUpdate();

        tx2.commit();

        System.out.println("Deleted Rows = "+result);

        session.close();
        sf.close();
    }
}