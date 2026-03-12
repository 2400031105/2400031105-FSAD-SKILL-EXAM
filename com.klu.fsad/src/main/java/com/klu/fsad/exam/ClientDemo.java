package com.klu.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record
        Movie m = new Movie();
        m.setId(101);
        m.setName("RRR");
        m.setDate("2022-03-25");
        m.setStatus("Released");
        m.setRating(9.0);

        session.save(m);

        // HQL Update using positional parameters
        String hql = "update Movie set name=?0, status=?1 where id=?2";

        Query query = session.createQuery(hql);
        query.setParameter(0, "RRR Updated");
        query.setParameter(1, "Blockbuster");
        query.setParameter(2, 101);

        int rows = query.executeUpdate();

        System.out.println("Rows Updated: " + rows);

        tx.commit();
        session.close();
        sf.close();
    }
}